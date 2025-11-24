package com.bookelle.model.dto;

import com.bookelle.model.Appointment;
import com.bookelle.model.AppointmentStatus;

import java.time.LocalDate;
import java.time.LocalTime;

public record AppointmentDto(
        Long id,
        LocalDate date,
        LocalTime time,
        String clinicName,
        Integer employee,
        Integer client,
        String service,
        AppointmentStatus status
) {
    public static AppointmentDto toDTO(Appointment appointment) {
        return new AppointmentDto(appointment.getId(),appointment.getDate(), appointment.getTime(), appointment.getClinic().getName(), appointment.getEmployee().getId(), appointment.getClient().getId()
                , appointment.getServiceType().getName(), appointment.getStatus());
    }
}
