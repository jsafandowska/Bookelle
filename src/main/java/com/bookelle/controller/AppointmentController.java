package com.bookelle.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import com.bookelle.model.Appointment;
import com.bookelle.model.command.CreateAppointmentCommand;
import com.bookelle.model.dto.AppointmentDto;
import com.bookelle.service.AppointmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService appointmentService;

    @PostMapping
    public ResponseEntity<AppointmentDto> createAppointment(@RequestBody @Valid CreateAppointmentCommand command) {
        Appointment appointment = appointmentService.createAppointment(command);
        return ResponseEntity.status(HttpStatus.CREATED).body(AppointmentDto.toDTO(appointment));
    }

    @PostMapping("/{appointmentId}/cancel")
    public ResponseEntity<AppointmentDto> cancelAppointment(@PathVariable Long appointmentId) {
        Appointment cancelled = appointmentService.cancelAppointment(appointmentId);
        return ResponseEntity.ok(AppointmentDto.toDTO(cancelled));
    }

    @PostMapping("/{appointmentId}/complete")
    public ResponseEntity<AppointmentDto> completeAppointment(@PathVariable Long appointmentId) {
        Appointment completed = appointmentService.completeAppointment(appointmentId);
        return ResponseEntity.ok(AppointmentDto.toDTO(completed));
    }

    @PostMapping("/{appointmentId}/no-show")
    public ResponseEntity<AppointmentDto> markNoShow(@PathVariable Long appointmentId) {
        Appointment noShow = appointmentService.markNoShow(appointmentId);
        return ResponseEntity.ok(AppointmentDto.toDTO(noShow));
    }

    @DeleteMapping("/{appointmentId}")
    public ResponseEntity<Void> deleteAppointment(@PathVariable Long appointmentId) {
        appointmentService.deleteAppointment(appointmentId);
        return ResponseEntity.noContent().build();
    }

}
