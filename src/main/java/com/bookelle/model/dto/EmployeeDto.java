package com.bookelle.model.dto;

import lombok.Getter;
import lombok.Setter;
import com.bookelle.model.Role;

import java.time.LocalDate;

@Getter
@Setter
public class EmployeeDto extends PersonDto{
    private Role role;
    private Long clinicId;

    public EmployeeDto(int id, String firstName, String lastName, LocalDate dateOfBirth, String email, String phoneNumber, Long version, Role role, Long clinicId) {
        super(id, firstName, lastName, dateOfBirth, email, phoneNumber, version);
        this.role = role;
        this.clinicId = clinicId;
    }
}
