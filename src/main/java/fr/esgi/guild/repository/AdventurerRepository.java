package fr.esgi.guild.repository;

import fr.esgi.guild.model.Adventurer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdventurerRepository extends JpaRepository<Adventurer, Long> {
}
