package com.bookelle.event.view;

import com.bookelle.model.Employee;

import java.util.Optional;

public record EmployeeView(
        Integer id,
        String firstName,
        String lastName,
        String email,
        String clinic
) {
    public static EmployeeView from(Employee e) {
        return new EmployeeView(
                e.getId(),
                e.getFirstName(),
                e.getLastName(),
                e.getEmail(),
                Optional.ofNullable(e.getClinic())
                        .map(clinic -> clinic.getName())
                        .orElse(null)
        );
    }
}
