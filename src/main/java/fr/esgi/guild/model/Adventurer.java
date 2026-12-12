package fr.esgi.guild.model;

import jakarta.persistence.*;

@Entity
public class Adventurer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String gender;
    private String race;
    private int age;
    private String job;
    private int rank;

    // Constructeur vide pour JPA
    public Adventurer() { }

    // Constructeur pour Adventurer
    public Adventurer(String name, String gender, String race, int age, String job, int rank) {
        this.name = name;
        this.gender = gender;
        this.race = race;
        this.age = age;
        this.job = job;
        this.rank = rank;
    }

    // GETTERS ET SETTERS
    // Id
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    // Name
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    // Gender
    public String getGender() {
        return gender;
    }
    public void setGender(String gender) {
        this.gender = gender;
    }

    // Race
    public String getRace() {
        return race;
    }
    public void setRace(String race) {
        this.race = race;
    }

    // Age
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }

    // Job
    public String getJob() {
        return job;
    }
    public void setJob(String job) {
        this.job = job;
    }

    // Rank
    public int getRank() {
        return rank;
    }
    public void setRank(int rank) {
        this.rank = rank;
    }

    // Méthode pour savoir si l'aventurier est un vétéran
    public boolean isVeteran() {
        return this.rank >= 10;
    }
}
