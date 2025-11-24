package com.bookelle.event.view;

import com.bookelle.model.ServiceType;

import java.math.BigDecimal;

public record ServiceTypeView(
        Long id,
        String name,
        Integer durationMinutes,
        BigDecimal price
) {
    public static ServiceTypeView from(ServiceType s) {
        return new ServiceTypeView(
                s.getId(),
                s.getName(),
                s.getDurationMinutes(),
                s.getPrice()
        );
    }
}