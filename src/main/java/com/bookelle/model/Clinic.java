package com.bookelle.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@NoArgsConstructor
@Getter
@Setter
@AllArgsConstructor
@DiscriminatorValue("clinic")
public class Clinic {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String address;
    private String phoneNumber;
    private String email;
    private String websiteUrl;
    private String description;
    private String nip;
    private String city;
    private Double latitude;
    private Double longitude;
    private boolean acceptsOnlineReservations;

    @OneToMany(mappedBy = "clinic")
    private Set<Employee> employees = new HashSet<>();
    @OneToMany(mappedBy = "clinic")
    private Set<ServiceType> serviceTypes = new HashSet<>();
    @OneToMany(mappedBy = "clinic", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Appointment> appointments = new HashSet<>();

    public Clinic(String name, String address, String phoneNumber, String email, String websiteUrl,
                  String description, String nip, String city, Double latitude, Double longitude,
                  boolean acceptsOnlineReservations) {
        this.name = name;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.websiteUrl = websiteUrl;
        this.description = description;
        this.nip = nip;
        this.city = city;
        this.latitude = latitude;
        this.longitude = longitude;
        this.acceptsOnlineReservations = acceptsOnlineReservations;
    }

}
