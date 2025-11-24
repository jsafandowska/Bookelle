package com.bookelle.model;


import com.querydsl.core.annotations.PropertyType;
import com.querydsl.core.annotations.QueryType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@NoArgsConstructor
@Getter
@Setter
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "type")
public abstract class Person {
    @QueryType(PropertyType.STRING)
    @Column(name = "type", insertable = false, updatable = false)
    private String type;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    @Column(unique = true)
    private String email;
    @Column(unique = true)
    private String phoneNumber;
    @Version
    private Long version;

    public Person(String type, String firstName, String lastName, LocalDate dateOfBirth, String email, String phoneNumber) {
        this.type = type;
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public Person(Person source) {
        this.type = source.type;
        this.id = source.id;
        this.firstName = source.firstName;
        this.lastName = source.lastName;
        this.dateOfBirth = source.dateOfBirth;
        this.email = source.email;
        this.phoneNumber= source.phoneNumber;
        this.version = source.version;
    }

    public abstract Person copy();
}