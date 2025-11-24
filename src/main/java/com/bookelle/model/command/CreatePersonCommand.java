package com.bookelle.model.command;


import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.bookelle.model.PersonParameter;
import com.bookelle.validation.annotation.CheckEntityType;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreatePersonCommand {
    @NotNull
    @CheckEntityType
    private String type;

    @NotEmpty
    private List<PersonParameter> parameters;
}


