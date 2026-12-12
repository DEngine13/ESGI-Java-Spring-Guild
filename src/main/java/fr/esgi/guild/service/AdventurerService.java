package fr.esgi.guild.service;

import fr.esgi.guild.model.Adventurer;
import fr.esgi.guild.repository.AdventurerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class AdventurerService {

    private final AdventurerRepository adventurerRepository;

    public AdventurerService(AdventurerRepository adventurerRepository) {
        this.adventurerRepository = adventurerRepository;
    }

    // Afficher tous les aventuriers
    public List<Adventurer> all() {
        return adventurerRepository.findAll();
    }

    // Afficher un seul aventurier
    public Adventurer findById(Long id) {
        return adventurerRepository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND, "Adventurer " + id + " was not found"));
    }

    // Ajouter un aventurier
    public Adventurer add(Adventurer adventurer) {
        adventurer.setId(null); // Id en null, car on ajoute un aventurier
        return adventurerRepository.save(adventurer);
    }

    // Modifier un aventurier
    public Adventurer edit(Long id, Adventurer adventurer) {
        findById(id); // Si on ne trouve pas d'aventurier avec cet Id, on déclenche une 404 comme écrit dans findById()
        adventurer.setId(id); // Ici, l'Id est rempli, Spring comprend avec save() qu'il s'agit d'un "update"
        return adventurerRepository.save(adventurer);
    }

    // Supprimer un aventurier
    public void delete(Long id) {
        adventurerRepository.delete(findById(id));
    }
}
