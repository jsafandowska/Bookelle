package com.bookelle.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@NoArgsConstructor
@Getter
@Setter
@Table(
        uniqueConstraints = @UniqueConstraint(
                columnNames = {"date", "time", "employee_id"}
        )
)
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private LocalDate date;

    @NotNull
    private LocalTime time;

    @ManyToOne(optional = false)
    private Clinic clinic;

    @ManyToOne(optional = false)
    private Employee employee;

    @ManyToOne(optional = false)
    private Client client;

    @ManyToOne(optional = false)
    private ServiceType serviceType;

    @Enumerated(EnumType.STRING)
    private AppointmentStatus status = AppointmentStatus.PLANNED;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
