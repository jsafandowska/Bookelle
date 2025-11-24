package com.bookelle.model.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class ClientDto extends PersonDto {
     private long amountOfAppointments;

    public ClientDto(int id, String firstName, String lastName, LocalDate dateOfBirth, String email, String phoneNumber, Long version, long amountOfAppointments) {
        super(id, firstName, lastName, dateOfBirth, email, phoneNumber, version);
        this.amountOfAppointments = amountOfAppointments;
    }
}