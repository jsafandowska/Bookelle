package com.bookelle.service;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import com.bookelle.model.Clinic;
import com.bookelle.model.ServiceType;
import com.bookelle.model.command.CreateClinicCommand;
import com.bookelle.model.command.CreateServiceTypeCommand;
import com.bookelle.model.command.EditServiceTypeCommand;
import com.bookelle.repository.ClinicRepository;
import com.bookelle.repository.ServiceTypeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class SalonManagementService {

    private final ClinicRepository clinicRepository;
    private final ServiceTypeRepository serviceTypeRepository;

    @Transactional
    public Clinic createClinic(CreateClinicCommand command) {
        log.info("Creating clinic: {}", command.name());
        return clinicRepository.saveAndFlush(
                new Clinic(
                        command.name(),
                        command.address(),
                        command.phoneNumber(),
                        command.email(),
                        command.websiteUrl(),
                        command.description(),
                        command.nip(),
                        command.city(),
                        command.latitude(),
                        command.longitude(),
                        command.acceptsOnlineReservations()
                ));
    }


    @Transactional
    public void deleteClinic(Integer clinicId) {
        log.info("Deleting clinic with id: {}", clinicId);
        clinicRepository.deleteById(clinicId);
    }

    @Transactional
    public ServiceType addServiceToClinic(CreateServiceTypeCommand command) {
        Clinic clinic = clinicRepository.findById(command.clinicId())
                .orElseThrow(() -> new IllegalArgumentException("Clinic not found with id: " + command.clinicId()));

        ServiceType service = new ServiceType();
        service.setName(command.name());
        service.setDescription(command.description());
        service.setPrice(command.price());
        service.setDurationMinutes(command.durationMinutes());
        service.setClinic(clinic);
        log.info("Adding service '{}' to clinic '{}'", command.name(), clinic.getName());
        return serviceTypeRepository.save(service);
    }

    @Transactional
    public void editService(Integer serviceId, EditServiceTypeCommand command) {
        ServiceType service = serviceTypeRepository.findById(serviceId)
                .orElseThrow(() -> new IllegalArgumentException("Service not found with id: " + serviceId));
        service.setName(command.name());
        service.setDescription(command.description());
        service.setPrice(command.price());
        service.setDurationMinutes(command.durationMinutes());
        log.info("Edited service with id: {}", serviceId);
    }

    @Transactional
    public void deleteService(Integer serviceId) {
        log.info("Deleting service with id: {}", serviceId);
        serviceTypeRepository.deleteById(serviceId);
    }
}
