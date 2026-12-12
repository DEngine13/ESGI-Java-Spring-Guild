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

    public List<Adventurer> all() {
        return adventurerRepository.findAll();
    }

    public Adventurer findById(Long id) {
        return adventurerRepository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND, "Adventurer " + id + " was not found"));
    }
}
