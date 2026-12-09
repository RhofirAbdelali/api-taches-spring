package fr.rhofir.taches;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class TacheControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private TacheRepository repository;

    @Test
    void creerPuisListerUneTache() throws Exception {
        repository.deleteAll();

        mockMvc.perform(post("/api/taches")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"titre\":\"Écrire le README\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.titre").value("Écrire le README"))
                .andExpect(jsonPath("$.terminee").value(false));

        mockMvc.perform(get("/api/taches"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)));
    }

    @Test
    void refuseUnTitreVide() throws Exception {
        mockMvc.perform(post("/api/taches")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"titre\":\"\"}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void modifierPuisSupprimer() throws Exception {
        Tache t = new Tache();
        t.setTitre("À faire");
        t = repository.save(t);

        mockMvc.perform(put("/api/taches/" + t.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"titre\":\"Fait\",\"terminee\":true}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.terminee").value(true));

        mockMvc.perform(delete("/api/taches/" + t.getId()))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/taches/" + t.getId()))
                .andExpect(status().isNotFound());
    }
}
