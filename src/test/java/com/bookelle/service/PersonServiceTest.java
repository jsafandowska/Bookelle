package com.bookelle.service;

import com.bookelle.facade.PersonFacade;
import com.bookelle.model.Client;
import com.bookelle.model.Person;
import com.bookelle.model.PersonParameter;
import com.bookelle.model.command.CreatePersonCommand;
import com.bookelle.model.command.UpdatePersonCommand;
import com.bookelle.model.dto.PersonDto;
import com.bookelle.repository.PersonRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PersonServiceTest {

    @Mock
    private PersonRepository personRepository;

    @Mock
    private Map<String, PersonFacade> facades;

    @InjectMocks
    private PersonService personService;

    @Test
    void shouldCreatePerson() {
        CreatePersonCommand command = new CreatePersonCommand("client", List.of(
                new PersonParameter("firstName", "John"),
                new PersonParameter("lastName", "Doe"),
                new PersonParameter("dateOfBirth", "1990-01-01"),
                new PersonParameter("email", "john.doe@example.com"),
                new PersonParameter("phoneNumber", "555666777")));

        PersonFacade facade = mock(PersonFacade.class);
        when(facades.get("clientFacade")).thenReturn(facade);
        Person person = new Client();
        when(facade.createPerson(command.getParameters())).thenReturn(person);
        when(personRepository.saveAndFlush(person)).thenReturn(person);
        PersonDto dto = new PersonDto(1, "John", "Doe",
                LocalDate.parse("1990-01-01"), "john.doe@example.com", "555666777",0L);
        when(facade.toDto(person)).thenReturn(dto);
        PersonDto result = personService.createPerson(command);
        ;
        assertEquals("John", result.getFirstName());
        assertEquals("Doe", result.getLastName());
        assertEquals("john.doe@example.com", result.getEmail());
        assertEquals(0l,result.getVersion());
        verify(personRepository).saveAndFlush(person);
    }

    @Test
    void shouldUpdatePerson() {
        Client person = new Client();
        person.setId(1);
        person.setFirstName("John");
        person.setLastName("Doe");
        person.setEmail("john.doe@example.com");
        person.setPhoneNumber("555666777");

        UpdatePersonCommand command = new UpdatePersonCommand(1L, Map.of(
                "lastName", "Smith",
                "email", "jane.smith@example.com"
        ));

        Client updatedPerson = new Client(
                "client",
                "John",
                "Smith",
                LocalDate.of(1990, 1, 1),
                "jane.smith@example.com",
                "555666777"
        );

        PersonDto updatedDto = new PersonDto(
                1,
                "John",
                "Smith",
                LocalDate.of(1990, 1, 1),
                "jane.smith@example.com",
                "555666777",
                1L
        );

        PersonFacade clientFacade = mock(PersonFacade.class);
        when(facades.get("clientFacade")).thenReturn(clientFacade);
        when(clientFacade.updatePerson(any(Client.class), eq(command.getUpdates()))).thenReturn(updatedPerson);
        when(personRepository.findById(1)).thenReturn(Optional.of(person));
        when(personRepository.saveAndFlush(any(Client.class))).thenReturn(updatedPerson);
        when(personService.updatePerson(1, command)).thenReturn(updatedDto);
        PersonDto result = personService.updatePerson(1, command);
        assertEquals("John", result.getFirstName());
        assertEquals("Smith", result.getLastName());
        assertEquals("jane.smith@example.com", result.getEmail());
        assertEquals(1l,result.getVersion());

    }
}