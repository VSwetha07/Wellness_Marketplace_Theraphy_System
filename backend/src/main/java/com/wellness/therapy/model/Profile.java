package com.wellness.therapy.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "profiles")
public class Profile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String userEmail;

    private String firstName;
    private String lastName;
    private String headline;
    private String location;
    private String website;
    private String instagram;

    @Column(columnDefinition = "TEXT")
    private String aboutMe;
}
