package com.digiskill.academy.entity;


import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "registrations")
public class Registration {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String registrationId;

    private String name;
    private String email;

    @ManyToOne
    private Workshop workshop;

    private LocalDateTime registeredAt = LocalDateTime.now();

    public Registration() {}

    public Registration(String name, String email, Workshop workshop) {
        this.name = name;
        this.email = email;
        this.workshop = workshop;
    }

    public String getRegistrationId() {
        return registrationId;
    }
}
