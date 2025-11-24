package com.bookelle.service;

import com.bookelle.event.appointment.AppointmentEvent;
import com.bookelle.event.factory.AppointmentEventFactory;
import com.bookelle.kafka.producer.EventProducer;
import com.bookelle.model.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import com.bookelle.model.command.CreateAppointmentCommand;
import com.bookelle.repository.AppointmentRepository;
import com.bookelle.repository.ClinicRepository;
import com.bookelle.repository.PersonRepository;
import com.bookelle.repository.ServiceTypeRepository;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.concurrent.TimeUnit;


@Service
@RequiredArgsConstructor
@Slf4j
public class AppointmentService {
    private final RedissonClient redisson;
    private final AppointmentRepository appointmentRepository;
    private final ClinicRepository clinicRepository;
    private final PersonRepository personRepository;
    private final ServiceTypeRepository serviceTypeRepository;
    private final EventProducer eventProducer;
    private final AppointmentEventFactory eventFactory;
    private static final Duration COMPLETION_EARLIEST = Duration.ofMinutes(0);
    private static final Duration NO_SHOW_GRACE = Duration.ofMinutes(15);


    @Transactional
    public Appointment createAppointment(CreateAppointmentCommand command) {
        Clinic clinic = clinicRepository.findById(command.clinicId())
                .orElseThrow(() -> new IllegalArgumentException("Clinic not found: " + command.clinicId()));
        Employee employee = (Employee) personRepository.findById(command.employeeId())
                .orElseThrow(() -> new IllegalArgumentException("Employee not found: " + command.employeeId()));
        Client client = (Client) personRepository.findById(command.clientId())
                .orElseThrow(() -> new IllegalArgumentException("Client not found: " + command.clientId()));
        ServiceType serviceType = serviceTypeRepository.findById(command.serviceId())
                .orElseThrow(() -> new IllegalArgumentException("Service not found: " + command.serviceId()));

        String lockKey = "lock:slot:%d:%s:%s".formatted(
                command.employeeId(), command.date(), command.time());
        RLock lock = redisson.getLock(lockKey);

        boolean acquired = false;
        try {
            acquired = lock.tryLock(5, 10, TimeUnit.SECONDS);
            if (!acquired) {
                throw new IllegalStateException("Ten termin jest właśnie rezerwowany. Spróbuj za chwilę.");
            }

            boolean existsPlanned = appointmentRepository
                    .existsByDateAndTimeAndEmployeeAndStatus(command.date(), command.time(), employee, AppointmentStatus.PLANNED);
            if (existsPlanned) {
                throw new IllegalStateException("Termin zajęty.");
            }
            if (!employee.getClinic().getId().equals(clinic.getId())) {
                throw new IllegalStateException("Pracownik nie należy do tej kliniki");
            }

            Appointment a = new Appointment();
            a.setDate(command.date());
            a.setTime(command.time());
            a.setClinic(clinic);
            a.setEmployee(employee);
            a.setClient(client);
            a.setServiceType(serviceType);
            a.setStatus(AppointmentStatus.PLANNED);

            Appointment saved = appointmentRepository.save(a);
            log.info("Created appointment id={} for employee={}, date={}, time={}",
                    saved.getId(), employee.getId(), a.getDate(), a.getTime());
            AppointmentEvent event = eventFactory.create(saved);
            eventProducer.send("appointments", event);
            return saved;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Przerwano rezerwację slotu");
        } finally {
            if (acquired && lock.isHeldByCurrentThread()) lock.unlock();
        }
    }

    @Transactional
    public Appointment cancelAppointment(Long appointmentId) {
        Appointment appointment = get(appointmentId);
        ensureStatus(appointment, AppointmentStatus.PLANNED, "Tylko zaplanowaną wizytę można anulować.");
        LocalDateTime start = appointment.getDate().atTime(appointment.getTime());
        if (LocalDateTime.now().isAfter(start)) {
            throw new IllegalStateException("Wizyta już się rozpoczęła – nie można anulować.");
        }

        appointment.setStatus(AppointmentStatus.CANCELLED);
        AppointmentEvent event = eventFactory.cancel(appointment);
        eventProducer.send("appointments", event);
        log.info("Cancelled appointment id={}", appointment.getId());
        return appointment;
    }

    @Transactional
    public Appointment completeAppointment(Long appointmentId) {
        Appointment a = get(appointmentId);
        ensureStatus(a, AppointmentStatus.PLANNED, "Tylko zaplanowaną wizytę można oznaczyć jako zakończoną.");
        LocalDateTime end = a.getDate().atTime(a.getTime())
                .plusMinutes(a.getServiceType().getDurationMinutes());
        if (LocalDateTime.now().isBefore(end.minus(COMPLETION_EARLIEST))) {
            throw new IllegalStateException("Nie można zakończyć przed końcem wizyty.");
        }

        a.setStatus(AppointmentStatus.COMPLETED);
        log.info("Completed appointment id={}", a.getId());
        AppointmentEvent event = eventFactory.complete(a);
        eventProducer.send("appointments", event);
        return a;
    }

    @Transactional
    public Appointment markNoShow(Long appointmentId) {
        Appointment a = get(appointmentId);
        ensureStatus(a, AppointmentStatus.PLANNED, "Tylko zaplanowaną wizytę można oznaczyć jako no-show.");

        LocalDateTime start = a.getDate().atTime(a.getTime());
        if (LocalDateTime.now().isBefore(start.plus(NO_SHOW_GRACE))) {
            throw new IllegalStateException("Za wcześnie na oznaczenie 'no-show'.");
        }

        a.setStatus(AppointmentStatus.NO_SHOW);
        log.info("Marked NO_SHOW appointment id={}", a.getId());
        AppointmentEvent event = eventFactory.markNoShow(a);
        eventProducer.send("appointments", event);
        return a;
    }

    @Transactional
    public void deleteAppointment(Long appointmentId) {
        Appointment a = get(appointmentId);
        if (a.getStatus() != AppointmentStatus.CANCELLED) {
            throw new IllegalStateException("W tym systemie usuwamy tylko anulowane wizyty.");
        }
        appointmentRepository.delete(a);
        log.info("Hard-deleted appointment id={}", appointmentId);
    }

    private Appointment get(Long id) {
        return appointmentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Appointment not found: " + id));
    }

    private static void ensureStatus(Appointment a, AppointmentStatus required, String msg) {
        if (a.getStatus() != required) throw new IllegalStateException(msg);
    }
}
