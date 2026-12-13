package fr.esgi.guild.controller;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@ActiveProfiles("test")
@AutoConfigureMockMvc
@Transactional
public class SecurityTest {

    @Autowired
    private MockMvc mockMvc;

    // 200, n'importe quel utilisateur peut consulter
    @Test
    void everyoneCanSeeAllAdventurers() throws Exception {
        mockMvc.perform(get("/api/adventurers"))
                .andExpect(status().isOk());
    }

    // 401, pas autorisé à supprimer un aventurier si on est pas connecté
    @Test
    void withoutAccountCannotDeleteAdventurer() throws Exception {
        mockMvc.perform(delete("/api/adventurers/1"))
                .andExpect(status().isUnauthorized());
    }

    // 403, interdit car on est bien connecté cette fois, mais on n'est pas GUILDMASTER
    @Test
    void cannotDeleteAdventurerNotGuildMaster() throws Exception {
        mockMvc.perform(delete("/api/adventurers/1")
                        .with(httpBasic("Adventurer", "adventurer123")))
                .andExpect(status().isForbidden());
    }

    // 204, no content par convention après suppression réussie
    @Test
    void guildMasterCanDelete() throws Exception {
        mockMvc.perform(delete("/api/adventurers/2")
                        .with(httpBasic("GuildMaster", "guildmaster123")))
                .andExpect(status().isNoContent());
    }

    // 401 : pas autorisé à se connecter car mauvais mot de passe
    @Test
    void wrongPasswordCannotLogin() throws Exception {
        mockMvc.perform(delete("/api/adventurers/2")
                        .with(httpBasic("GuildMaster", "wrong")))
                .andExpect(status().isUnauthorized());
    }
}
