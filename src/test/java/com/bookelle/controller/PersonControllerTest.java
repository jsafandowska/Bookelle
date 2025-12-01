package com.bookelle.controller;

import com.bookelle.Main;
import com.bookelle.model.PersonParameter;
import com.bookelle.model.command.CreatePersonCommand;
import com.bookelle.model.command.UpdatePersonCommand;
import com.bookelle.model.dto.ClientDto;
import com.bookelle.model.dto.PersonDto;
import com.bookelle.service.PersonService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Map;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@SpringBootTest(classes = Main.class)
@AutoConfigureMockMvc
@ActiveProfiles("tests")
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class PersonControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private PersonService personService;
    @MockBean
    private RedissonClient redissonClient;


    @Test
    @WithMockUser(username = "admin", roles = {"ADMIN"})
    public void shouldCreateEmployee() throws Exception {
        Map<String, String> parameters = Map.of(
                "firstName", "John",
                "lastName", "Doe",
                "dateOfBirth", "1990-01-01",
                "email", "john.doe@example.com",
                "phoneNumber", "555666777"
        );

        CreatePersonCommand command = new CreatePersonCommand("client",
                parameters.entrySet()
                        .stream()
                        .map(e -> new PersonParameter(e.getKey(), e.getValue()))
                        .toList()
        );

        String json = objectMapper.writeValueAsString(command);
        String responseString = mockMvc.perform(post("/api/v1/people")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.firstName").value("John"))
                .andExpect(jsonPath("$.lastName").value("Doe"))
                .andExpect(jsonPath("$.dateOfBirth").value("1990-01-01"))
                .andExpect(jsonPath("$.email").value("john.doe@example.com"))
                .andExpect(jsonPath("$.phoneNumber").value("555666777"))
                .andExpect(jsonPath("$.version").value(0L))
                .andReturn()
                .getResponse()
                .getContentAsString();
        ClientDto savedEmployee = objectMapper.readValue(responseString, ClientDto.class);
        PersonDto recentlyAdded = personService.findPerson(savedEmployee.getId());
        Assertions.assertEquals("John", recentlyAdded.getFirstName());
        Assertions.assertEquals("Doe", recentlyAdded.getLastName());
        Assertions.assertEquals(LocalDate.of(1990,1,1), recentlyAdded.getDateOfBirth());
        Assertions.assertEquals("john.doe@example.com", recentlyAdded.getEmail());
        Assertions.assertEquals("555666777", recentlyAdded.getPhoneNumber());
        Assertions.assertEquals(0L, recentlyAdded.getVersion());
    }


    @Test
    @WithMockUser(username = "admin", roles = {"ADMIN"})
    public void shouldUpdatePerson() throws Exception {
        Map<String, String> parameters = Map.of(
                "firstName", "John",
                "lastName", "Doe",
                "dateOfBirth", "1990-01-01",
                "email", "john.doe@example.com",
                "phoneNumber", "555666777"
        );

        PersonDto personDto = personService.createPerson(new CreatePersonCommand("client",
                parameters.entrySet()
                        .stream()
                        .map(e -> new PersonParameter(e.getKey(), e.getValue()))
                        .toList()));

        UpdatePersonCommand command = new UpdatePersonCommand(
                0L,
                Map.of("lastName", "Smith", "email", "john.smith@example.com")
        );

        String json = objectMapper.writeValueAsString(command);
        String responseString = mockMvc.perform(put("/api/v1/people/" + personDto.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName").value("John"))
                .andExpect(jsonPath("$.lastName").value("Smith"))
                .andExpect(jsonPath("$.dateOfBirth").value("1990-01-01"))
                .andExpect(jsonPath("$.email").value("john.smith@example.com"))
                .andExpect(jsonPath("$.phoneNumber").value("555666777"))
                .andExpect(jsonPath("$.version").value(1L))
                .andReturn()
                .getResponse()
                .getContentAsString();
        ClientDto updatedEmployee = objectMapper.readValue(responseString, ClientDto.class);
        PersonDto recentlyUpdated = personService.findPerson(updatedEmployee.getId());
        Assertions.assertEquals("John", recentlyUpdated.getFirstName());
        Assertions.assertEquals("Smith", recentlyUpdated.getLastName());
        Assertions.assertEquals(LocalDate.of(1990,1,1), recentlyUpdated.getDateOfBirth());
        Assertions.assertEquals("john.smith@example.com", recentlyUpdated.getEmail());
        Assertions.assertEquals("555666777", recentlyUpdated.getPhoneNumber());
        Assertions.assertEquals(1L, recentlyUpdated.getVersion());
        Assertions.assertEquals(personDto.getId(), recentlyUpdated.getId());
    }

    @Test
    @WithMockUser(username = "admin", roles = {"ADMIN"})
    public void shouldNotUpdatePersonDueToOptimisticLock() throws Exception {
        Map<String, String> parameters = Map.of(
                "firstName", "John",
                "lastName", "Doe",
                "dateOfBirth", "1990-01-01",
                "email", "john.doe@example.com",
                "phoneNumber", "555666777"
        );
        PersonDto personDto = personService.createPerson(new CreatePersonCommand(
                "client",
                parameters.entrySet()
                        .stream()
                        .map(e -> new PersonParameter(e.getKey(), e.getValue()))
                        .toList()
        ));
        UpdatePersonCommand command = new UpdatePersonCommand(
                -1L,
                Map.of("firstName", "Jane", "lastName", "Smith")
        );
        String json = objectMapper.writeValueAsString(command);
        mockMvc.perform(put("/api/v1/people/" + personDto.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.messages[0]").value(Matchers.containsString("Optimistic Locking")));
    }
}