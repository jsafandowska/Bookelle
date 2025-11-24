package com.bookelle.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.bookelle.security.model.UserAccount;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@NoArgsConstructor
@Getter
@Setter
@DiscriminatorValue("employee")
public class Employee extends Person {
    @Enumerated(EnumType.STRING)
    private Role role;
    @OneToOne(mappedBy = "employee", cascade = CascadeType.ALL, orphanRemoval = true)
    private UserAccount userAccount;
    @ManyToOne
    private Clinic clinic;
    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Appointment> employeeAppointments = new HashSet<>();

    public Employee(String type, String firstName, String lastName, LocalDate dateOfBirth, String email, String phoneNumber, Role role, Clinic clinic) {
        super(type, firstName, lastName, dateOfBirth, email, phoneNumber);
        this.role = role;
        this.clinic = clinic;
    }

    public Employee(Employee source) {
        super(source);
        this.role = source.role;
        this.clinic = source.clinic;
        this.employeeAppointments = new HashSet<>(source.employeeAppointments);
    }

    @Override
    public Person copy() {
        return new Employee(this);
    }
}
