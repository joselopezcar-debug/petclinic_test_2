package com.tecsup.petclinic.webs;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jayway.jsonpath.JsonPath;
import com.tecsup.petclinic.entities.Specialty;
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
public class SpecialtyControllerTest {

    private static final ObjectMapper om = new ObjectMapper();

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testCreateSpecialty() throws Exception {

        Specialty specialty = new Specialty();
        specialty.setName("Radiology");

        mockMvc.perform(post("/specialties")
                        .content(om.writeValueAsString(specialty))
                        .header(HttpHeaders.CONTENT_TYPE,
                                MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name",
                        is("Radiology")));
    }

    @Test
    public void testFindAllSpecialties() throws Exception {

        mockMvc.perform(get("/specialties"))
                .andExpect(status().isOk());
    }

    @Test
    public void testDeleteSpecialty() throws Exception {

        Specialty specialty = new Specialty();
        specialty.setName("DeleteTest");

        ResultActions actions =
                mockMvc.perform(post("/specialties")
                        .content(om.writeValueAsString(specialty))
                        .header(HttpHeaders.CONTENT_TYPE,
                                MediaType.APPLICATION_JSON));

        String response =
                actions.andReturn()
                        .getResponse()
                        .getContentAsString();

        Integer id =
                JsonPath.parse(response).read("$.id");

        mockMvc.perform(delete("/specialties/" + id))
                .andExpect(status().isOk());
    }
}
