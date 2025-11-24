package com.bookelle.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import com.bookelle.model.Clinic;
import com.bookelle.model.ServiceType;
import com.bookelle.model.command.CreateClinicCommand;
import com.bookelle.model.command.CreateServiceTypeCommand;
import com.bookelle.model.command.EditServiceTypeCommand;
import com.bookelle.model.dto.ClinicDto;
import com.bookelle.model.dto.ServiceTypeDto;
import com.bookelle.service.SalonManagementService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/clinics")
@RequiredArgsConstructor
public class SalonManagementController {


    private final SalonManagementService salonService;

    @PostMapping
    public ResponseEntity<ClinicDto> createClinic(@RequestBody @Valid CreateClinicCommand command) {
        Clinic saved = salonService.createClinic(command);
        return ResponseEntity.status(HttpStatus.CREATED).body(ClinicDto.toDTO(saved));
    }

    @DeleteMapping("/{clinicId}")
    public ResponseEntity<Void> deleteClinic(@PathVariable Integer clinicId) {
        salonService.deleteClinic(clinicId);
        return ResponseEntity.noContent().build();
    }


    @PostMapping("/{clinicId}/services")
    public ResponseEntity<ServiceTypeDto> addServiceToClinic(
            @PathVariable Integer clinicId,
            @RequestBody @Valid CreateServiceTypeCommand command) {
        ServiceType service = salonService.addServiceToClinic(command);
        return ResponseEntity.status(HttpStatus.CREATED).body(ServiceTypeDto.toDto(service));
    }


    @PutMapping("/clinicId/services/{serviceId}")
    public ResponseEntity<Void> editService(
            @PathVariable Integer serviceId,
            @RequestBody @Valid EditServiceTypeCommand command) {
        salonService.editService(serviceId, command);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{serviceId}")
    public ResponseEntity<Void> deleteService(@PathVariable Integer serviceId) {
        salonService.deleteService(serviceId);
        return ResponseEntity.noContent().build();
    }
}

