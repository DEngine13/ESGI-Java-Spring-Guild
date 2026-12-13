package fr.esgi.guild.controller;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import fr.esgi.guild.dto.AdventurerDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.json.JsonMapper;

@SpringBootTest
@ActiveProfiles("test")
@AutoConfigureMockMvc
@Transactional
public class AdventurerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JsonMapper jsonMapper;   // objet Java -> JSON

    // OBTENIR TOUS LES AVENTURIERS : 200 et les trois aventuriers de data-test.sql apparaissent
    @Test
    void getAllAdventurers() throws Exception {
        mockMvc.perform(get("/api/adventurers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(3)));
    }

    // OBTENIR UN AVENTURIER : 200 avec le bon nom d'aventurier
    @Test
    void getOneAdventurer() throws Exception {
        mockMvc.perform(get("/api/adventurers/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Killuambda"));
    }

    // TENTER D'OBTENIR UN AVENTURIER INCONNU : 404
    @Test
    void getUnknownAdventurer() throws Exception {
        mockMvc.perform(get("/api/adventurers/999"))
                .andExpect(status().isNotFound());
    }

    // CRÉER UN AVENTURIER : 201
    @Test
    @WithMockUser
    void createAnAdventurer() throws Exception {
        AdventurerDto adventurer = new AdventurerDto(null, "Gandalfava", "Male", "Maia", 2000, "Wizard", 20);
        String json = jsonMapper.writeValueAsString(adventurer);

        mockMvc.perform(post("/api/adventurers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.name").value("Gandalfava"));
    }

    // TENTER DE CRÉER UN AVENTURIER AVEC UN NOM VIDE : 400
    @Test
    @WithMockUser
    void createAnAdventurerWithWrongValues() throws Exception {
        AdventurerDto adventurer = new AdventurerDto(null, "", "Male", "Maia", 2000, "Wizard", 20);
        String json = jsonMapper.writeValueAsString(adventurer);

        mockMvc.perform(post("/api/adventurers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest());
    }

    // MODIFIER UN AVENTURIER : 200 avec le même id mais un nouveau nom
    @Test
    @WithMockUser
    void editAnAdventurer() throws Exception {
        AdventurerDto adventurer = new AdventurerDto(null, "Killua", "Male", "Human", 14, "Assassin", 9);
        String json = jsonMapper.writeValueAsString(adventurer);

        mockMvc.perform(put("/api/adventurers/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Killua"));
    }

    // SUPPRIMER UN AVENTURIER : 204 (no content, convention après suppression)
    @Test
    @WithMockUser(roles = "GUILDMASTER")
    void deleteAnAdventurer() throws Exception {
        mockMvc.perform(delete("/api/adventurers/1"))
                .andExpect(status().isNoContent());
    }
}