package com.bookelle.model.command;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UpdatePersonCommand {
    @NotNull
    private Long expectedVersion;
    @NotNull
    private Map<String, Object> updates;
}