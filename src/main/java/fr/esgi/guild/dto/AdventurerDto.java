package fr.esgi.guild.dto;

import fr.esgi.guild.model.Adventurer;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record AdventurerDto(Long id, @NotBlank String name, @NotBlank String gender, @NotBlank String race, @Positive int age, @NotBlank String job, @Positive int rank) {

    // Du DTO vers l'Entité (le client envoie des données)
    public Adventurer adventurerDtoToAdventurer(Long id) {
        Adventurer adventurer = new Adventurer(name, gender, race, age, job, rank);
        adventurer.setId(id);
        return adventurer;
    }

    // De l'Entité vers le DTO (quand on envoie des données au client)
    public static AdventurerDto adventurerToAdventurerDto(Adventurer a) {
        return new AdventurerDto(a.getId(), a.getName(), a.getGender(), a.getRace(), a.getAge(), a.getJob(), a.getRank());
    }

}
