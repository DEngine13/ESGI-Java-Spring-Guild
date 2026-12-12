package fr.esgi.guild.dto;

import fr.esgi.guild.model.Adventurer;

public record AdventurerDto(Long id, String name, String gender, String race, int age, String job, int rank) {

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
