package com.bookelle.event.appointment;

import com.bookelle.event.view.ClientView;
import com.bookelle.event.view.ClinicView;
import com.bookelle.event.view.EmployeeView;
import com.bookelle.event.view.ServiceTypeView;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;


public record AppointmentEvent(
        Long appointmentId,
        ClinicView clinic,
        EmployeeView employee,
        ClientView client,
        ServiceTypeView service,
        LocalDate date,
        LocalTime time,
        String status,
        LocalDateTime createdAt
) {}