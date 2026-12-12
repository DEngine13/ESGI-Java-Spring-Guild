package fr.esgi.guild.controller;

import fr.esgi.guild.dto.AdventurerDto;
import fr.esgi.guild.model.Adventurer;
import fr.esgi.guild.service.AdventurerService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/adventurers")
public class AdventurerController {

    private final AdventurerService adventurerService;

    public AdventurerController(AdventurerService adventurerService) {
        this.adventurerService = adventurerService;
    }

    // GET ALL "/api/adventurers"
    @GetMapping
    public List<AdventurerDto> all() {
        List<AdventurerDto> results = new ArrayList<>();
        for (Adventurer adventurer : adventurerService.all()) {
            results.add(AdventurerDto.adventurerToAdventurerDto(adventurer));
        }
        return results;
    }

    // GET ONE "/api/adventurers/5"
    @GetMapping("/{id}")
    public AdventurerDto findById(@PathVariable Long id) {
        return AdventurerDto.adventurerToAdventurerDto(adventurerService.findById(id));
    }
}
