package com.bookelle.service;

import com.querydsl.core.types.Predicate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import com.bookelle.exception.PersonNotFoundException;
import com.bookelle.facade.PersonFacade;
import com.bookelle.model.Person;
import com.bookelle.model.command.CreatePersonCommand;
import com.bookelle.model.command.UpdatePersonCommand;
import com.bookelle.model.dto.PersonDto;
import com.bookelle.model.query.FindPersonQuery;
import com.bookelle.model.query.PersonPredicateContributorRegistry;
import com.bookelle.repository.PersonRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class PersonService {
        private final PersonRepository personRepository;
        private final Map<String, PersonFacade> facades;

        private final PersonPredicateContributorRegistry contributorRegistry;

        public PersonDto createPerson(CreatePersonCommand command) {
            PersonFacade facade = getFacadeForType(command.getType());
            log.info("Available facades: {}", facades.keySet());
            Person person = facade.createPerson(command.getParameters());
            person = personRepository.saveAndFlush(person);
            return facade.toDto(person);
        }

        @Transactional(readOnly = true)
        public Page<PersonDto> findPeople(FindPersonQuery query, Pageable pageable) {
            Predicate predicate = query.toPredicate(contributorRegistry);
            return personRepository.findAll(predicate, pageable)
                    .map(this::mapToDto);
        }

        @Transactional(readOnly = true)
        public PersonDto findPerson(int id) {
            Person person = personRepository.findById(id)
                    .orElseThrow(PersonNotFoundException::new);
            return mapToDto(person);
        }

        @Transactional
        public PersonDto updatePerson(int id, UpdatePersonCommand command) {
            Person person = personRepository.findById(id)
                    .orElseThrow(() -> new PersonNotFoundException("Person not found with id: " + id));
            Person detachedCopy = person.copy();
            PersonFacade facade = getFacadeFor(detachedCopy);
            facade.updatePerson(detachedCopy, command.getUpdates());
            detachedCopy.setVersion(command.getExpectedVersion());
            Person updated = personRepository.saveAndFlush(detachedCopy);
            return facade.toDto(updated);
        }

        private PersonDto mapToDto(Person person) {
            return getFacadeFor(person).toDto(person);
        }

        private PersonFacade getFacadeFor(Person person) {
            String facadeName = person.getClass().getSimpleName().toLowerCase() + "Facade";
            PersonFacade facade = facades.get(facadeName);
            if (facade == null) {
                throw new IllegalStateException("No facade found for type: " + person.getClass().getSimpleName());
            }
            return facade;
        }

        private PersonFacade getFacadeForType(String type) {
            String facadeName = type.toLowerCase() + "Facade";
            PersonFacade facade = facades.get(facadeName);
            if (facade == null) {
                throw new IllegalStateException("No facade found for type: " + type);
            }
            return facade;
        }
}
