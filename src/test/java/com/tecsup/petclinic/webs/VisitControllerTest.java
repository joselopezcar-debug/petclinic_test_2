package com.tecsup.petclinic.webs;

import com.tecsup.petclinic.entities.Pet;
import com.tecsup.petclinic.entities.Visit;
import com.tecsup.petclinic.repositories.PetRepository;
import com.tecsup.petclinic.repositories.VisitRepository;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;

import static org.hamcrest.CoreMatchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Slf4j
public class VisitControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private PetRepository petRepository;

    @Autowired
    private VisitRepository visitRepository;

    @Test
    public void testCreateVisit() throws Exception {

        String json = """
    {
        "visitDate": "2026-06-02",
        "description": "General Checkup",
        "pet": { "id": 1 }
    }
    """;

        mockMvc.perform(post("/visits")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.description", is("General Checkup")));
    }

    @Test
    public void testFindAllVisits() throws Exception {

        mockMvc.perform(get("/visits"))
                .andExpect(status().isOk());
    }

    @Test
    public void testDeleteVisit() throws Exception {

        Pet pet = petRepository.findById(1)
                .orElseThrow();

        Visit visit = new Visit();
        visit.setVisitDate(LocalDate.now());
        visit.setDescription("Delete Test");
        visit.setPet(pet);

        Visit saved = visitRepository.save(visit);

        mockMvc.perform(delete("/visits/" + saved.getId()))
                .andExpect(status().isOk());
    }
}
