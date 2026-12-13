package fr.esgi.guild.controller;

import fr.esgi.guild.dto.AdventurerDto;
import fr.esgi.guild.model.Adventurer;
import fr.esgi.guild.service.AdventurerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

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

    // POST "api/adventurers"
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED) // Cela permet d'indiquer un code 201 pour "created"
    public AdventurerDto add(@Valid @RequestBody AdventurerDto adventurerDto) {
        Adventurer adventurer = adventurerDto.adventurerDtoToAdventurer(null); // D'adventurerDto à Adventurer, c'est la base de données qui attribue l'Id, d'où le null ici
        Adventurer created = adventurerService.add(adventurer);

        return AdventurerDto.adventurerToAdventurerDto(created);
    }

    // DELETE "/api/adventurers/5"
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT) // Permet d'indiquer une 204 pour "no content", une convention pour une requête HTTP DELETE
    public void delete(@PathVariable Long id) {
        adventurerService.delete(id);
    }


    // PUT "/api/adventurers/5"
    @PutMapping("/{id}")
    public AdventurerDto edit(@PathVariable Long id, @Valid @RequestBody AdventurerDto adventurerDto) {
        Adventurer adventurer = adventurerDto.adventurerDtoToAdventurer(id);
        Adventurer updated = adventurerService.edit(id, adventurer);

        return AdventurerDto.adventurerToAdventurerDto(updated);
    }
}
