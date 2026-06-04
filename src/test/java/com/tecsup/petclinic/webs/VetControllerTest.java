package com.tecsup.petclinic.webs;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jayway.jsonpath.JsonPath;
import com.tecsup.petclinic.entities.Vet;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import static org.hamcrest.CoreMatchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Slf4j
public class VetControllerTest {

    private static final ObjectMapper om = new ObjectMapper();

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testCreateVet() throws Exception {

        Vet vet = new Vet();
        vet.setFirstName("Carlos");
        vet.setLastName("Perez");

        mockMvc.perform(post("/vets")
                        .content(om.writeValueAsString(vet))
                        .header(HttpHeaders.CONTENT_TYPE,
                                MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.firstName",
                        is("Carlos")))
                .andExpect(jsonPath("$.lastName",
                        is("Perez")));
    }

    @Test
    public void testFindAllVets() throws Exception {

        mockMvc.perform(get("/vets"))
                .andExpect(status().isOk());
    }

    @Test
    public void testDeleteVet() throws Exception {

        Vet vet = new Vet();
        vet.setFirstName("Delete");
        vet.setLastName("Test");

        ResultActions actions =
                mockMvc.perform(post("/vets")
                        .content(om.writeValueAsString(vet))
                        .header(HttpHeaders.CONTENT_TYPE,
                                MediaType.APPLICATION_JSON));

        String response =
                actions.andReturn()
                        .getResponse()
                        .getContentAsString();

        Integer id =
                JsonPath.parse(response).read("$.id");

        mockMvc.perform(delete("/vets/" + id))
                .andExpect(status().isOk());
    }
}
