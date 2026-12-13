package fr.esgi.guild.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    // RÈGLES D'ACCÈS
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(regles -> regles
                        .requestMatchers(HttpMethod.GET, "/api/**").permitAll()
                        .requestMatchers(HttpMethod.DELETE, "/api/adventurers/{id}").hasRole("GUILDMASTER")
                        .requestMatchers("/api/**").authenticated()
                        .anyRequest().permitAll())
                .httpBasic(Customizer.withDefaults())
                .csrf(csrf -> csrf.disable())
                .headers(headers -> headers
                        .frameOptions(frame -> frame.sameOrigin()));
        return http.build();
    }

    // CHIFFREMENT DES MOTS DE PASSE AVEC BCRYPT
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // COMPTES EN MÉMOIRE
    @Bean
    public UserDetailsService utilisateurs(PasswordEncoder encoder) {
        return new InMemoryUserDetailsManager(
                User.withUsername("Adventurer")
                        .password(encoder.encode("adventurer123"))
                        .roles("ADVENTURER").build(),
                User.withUsername("GuildMaster")
                        .password(encoder.encode("guildmaster123"))
                        .roles("GUILDMASTER").build());
    }
}
