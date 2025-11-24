package com.bookelle.event.view;

import com.bookelle.model.Appointment;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

public record AppointmentView(
        Long appointmentId,
        ClinicView clinic,
        FeedbackAuthorView employee,
        FeedbackAuthorView client,
        ServiceTypeView service,
        LocalDate date,
        LocalTime time,
        String status,
        LocalDateTime createdAt
) {
    public static AppointmentView from(Appointment a) {
        if (a == null) return null;

        return new AppointmentView(
                a.getId(),
                ClinicView.from(a.getClinic()),
                FeedbackAuthorView.from(a.getEmployee()),
                FeedbackAuthorView.from(a.getClient()),
                ServiceTypeView.from(a.getServiceType()),
                a.getDate(),
                a.getTime(),
                a.getStatus().name(),
                a.getCreatedAt()
        );
    }
}
