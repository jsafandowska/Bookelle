package com.bookelle.model.command;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalTime;

public record CreateAppointmentCommand(
            @NotNull LocalDate date,
            @NotNull LocalTime time,
            @NotNull Integer clinicId,
            @NotNull Integer employeeId,
            @NotNull Integer clientId,
            @NotNull Integer serviceId
    ) {}

