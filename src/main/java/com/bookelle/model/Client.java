package com.bookelle.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@NoArgsConstructor
@Getter
@Setter
@DiscriminatorValue("client")
public class Client extends Person {
    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Appointment> clientAppointments = new HashSet<>();

    public Client(String type, String firstName, String lastName, LocalDate dateOfBirth, String email, String phoneNumber) {
        super(type, firstName, lastName, dateOfBirth, email, phoneNumber);
    }

    public Client(Client source) {
        super(source);
        this.clientAppointments = new HashSet<>(source.clientAppointments);
    }

    @Override
    public Person copy() {
        return new Client(this);
    }
}
