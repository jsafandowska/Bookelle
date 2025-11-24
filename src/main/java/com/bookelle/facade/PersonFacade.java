package com.bookelle.facade;

import com.bookelle.model.Person;
import com.bookelle.model.PersonParameter;
import com.bookelle.model.dto.PersonDto;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


public interface PersonFacade<ENTITY extends Person, DTO extends PersonDto> {
    default ENTITY createPerson(List<PersonParameter> parameters) {
        return createPersonInternal(parameters.stream()
                .collect(Collectors.toMap(PersonParameter::getName, PersonParameter::getValue)));
    }

    ENTITY createPersonInternal(Map<String, String> parameters);

    DTO toDto(ENTITY entity);

    <T> ENTITY updatePerson(ENTITY entity, Map<String, T> updates);
}

