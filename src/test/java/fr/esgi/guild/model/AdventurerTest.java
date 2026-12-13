package fr.esgi.guild.model;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;

public class AdventurerTest {

    // Un aventurier de rang inférieur au titre de vétéran
    private final Adventurer hiberNata   = new Adventurer("HiberNata", "Female", "Human", 19, "Ninja", 8);

    // Un aventurier de rang égal au titre de vétéran
    private final Adventurer esCRONor = new Adventurer("EsCRONor", "Male", "Human", 40, "Knight", 10);

    // Un aventurier de rang supérieur au titre de vétéran
    private final Adventurer zenAsyncTsu = new Adventurer("ZenAsyncTsu", "Male",   "Human", 16, "Swordsman",  12);

    @Test
    void isVeteranUnder() {
        assertThat(hiberNata.isVeteran()).isFalse();
    }

    @Test
    void isVeteranEquals() {
        assertThat(esCRONor.isVeteran()).isTrue();
    }

    @Test
    void isVeteranAbove() {
        assertThat(zenAsyncTsu.isVeteran()).isTrue();
    }
}