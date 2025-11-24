package com.bookelle.event.view;

import com.bookelle.model.Clinic;

public record ClinicView(
        Long id,
        String name,
        String city,
        String address
) {
    public static ClinicView from(Clinic c) {
        return new ClinicView(
                c.getId(),
                c.getName(),
                c.getCity(),
                c.getAddress()
        );
    }
}
