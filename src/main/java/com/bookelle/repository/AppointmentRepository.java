package com.bookelle.repository;

import com.bookelle.model.Appointment;
import com.bookelle.model.AppointmentStatus;
import com.bookelle.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Optional;

public interface AppointmentRepository extends JpaRepository<Appointment, Integer> {
    boolean existsByDateAndTimeAndEmployeeAndStatus(
            LocalDate date, LocalTime time, Employee employee, AppointmentStatus status);
    Optional<Appointment> findById(Long id);
}
