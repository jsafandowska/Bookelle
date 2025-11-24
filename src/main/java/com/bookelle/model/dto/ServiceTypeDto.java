package com.bookelle.model.dto;

import com.bookelle.model.ServiceType;

import java.math.BigDecimal;

public record ServiceTypeDto(
        String name,
        String description,
        BigDecimal price,
        int durationMinutes) {
    public static ServiceTypeDto toDto(ServiceType service) {
        return new ServiceTypeDto(service.getName(),service.getDescription(),service.getPrice(),service.getDurationMinutes());
    }
}
