package com.wellness.therapy.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "practitioner_verifications")
public class PractitionerVerification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userEmail;
    private String specializations;
    private String licenseFileName;
    private String idFileName;
    private String status = "Pending Verification";
}
