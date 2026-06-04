package com.tecsup.petclinic.webs;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jayway.jsonpath.JsonPath;
import com.tecsup.petclinic.entities.Owner;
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
public class OwnerControllerTest {

    private static final ObjectMapper om = new ObjectMapper();

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testCreateOwner() throws Exception {

        Owner owner = new Owner();
        owner.setFirstName("Jose");
        owner.setLastName("Alonso");
        owner.setAddress("Av. Principal 123");
        owner.setCity("Lima");
        owner.setTelephone("999999999");

        mockMvc.perform(post("/owners")
                        .content(om.writeValueAsString(owner))
                        .header(HttpHeaders.CONTENT_TYPE,
                                MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.firstName",
                        is("Jose")))
                .andExpect(jsonPath("$.lastName",
                        is("Alonso")));
    }

    @Test
    public void testFindAllOwners() throws Exception {

        mockMvc.perform(get("/owners"))
                .andExpect(status().isOk());
    }

    @Test
    public void testDeleteOwner() throws Exception {

        Owner owner = new Owner();
        owner.setFirstName("Delete");
        owner.setLastName("Owner");
        owner.setAddress("Test");
        owner.setCity("Test");
        owner.setTelephone("123456789");

        ResultActions actions =
                mockMvc.perform(post("/owners")
                        .content(om.writeValueAsString(owner))
                        .header(HttpHeaders.CONTENT_TYPE,
                                MediaType.APPLICATION_JSON));

        String response =
                actions.andReturn()
                        .getResponse()
                        .getContentAsString();

        Long id =
                JsonPath.parse(response).read("$.id", Long.class);

        mockMvc.perform(delete("/owners/" + id))
                .andExpect(status().isOk());
    }
}
