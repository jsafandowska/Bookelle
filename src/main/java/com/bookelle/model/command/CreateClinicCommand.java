package com.bookelle.model.command;

import jakarta.validation.constraints.NotNull;

public record CreateClinicCommand(
        @NotNull String name,
        String address,
        String phoneNumber,
        String email,
        String websiteUrl,
        String description,
        String nip,
        String city,
        Double latitude,
        Double longitude,
        boolean acceptsOnlineReservations
) {}

