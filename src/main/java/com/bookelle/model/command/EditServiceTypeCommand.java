package com.bookelle.model.command;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record EditServiceTypeCommand(
        @NotNull String name,
        String description,
        @NotNull BigDecimal price,
        @NotNull Integer durationMinutes
) {}
