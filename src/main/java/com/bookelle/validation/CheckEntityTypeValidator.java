package com.bookelle.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.RequiredArgsConstructor;
import com.bookelle.facade.PersonFacade;
import com.bookelle.validation.annotation.CheckEntityType;

import java.util.Map;

@RequiredArgsConstructor
public class CheckEntityTypeValidator implements ConstraintValidator<CheckEntityType, String> {

    private final Map<String, PersonFacade> facades;


    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        return facades.containsKey(value.toLowerCase() + "Facade");
    }
}
