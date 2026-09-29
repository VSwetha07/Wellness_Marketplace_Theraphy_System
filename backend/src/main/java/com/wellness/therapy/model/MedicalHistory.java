package com.wellness.therapy.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table(name = "medical_histories")
public class MedicalHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String userEmail;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @JoinColumn(name = "history_id")
    private List<Medication> medications = new ArrayList<>();

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @JoinColumn(name = "history_id")
    private List<Diagnosis> diagnoses = new ArrayList<>();

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @JoinColumn(name = "history_id")
    private List<Surgery> surgeries = new ArrayList<>();

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @JoinColumn(name = "history_id")
    private List<Allergy> allergies = new ArrayList<>();

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @JoinColumn(name = "history_id")
    private List<FamilyHistoryItem> familyHistory = new ArrayList<>();

    @Data
    @Entity
    @Table(name = "medications")
    public static class Medication {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private String name;
        private String dosage;
        private String frequency;
        private String source;
    }

    @Data
    @Entity
    @Table(name = "diagnoses")
    public static class Diagnosis {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private String name;

        @Column(name = "record_year")
        private String year;

        @Column(columnDefinition = "TEXT")
        private String notes;
    }

    @Data
    @Entity
    @Table(name = "surgeries")
    public static class Surgery {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private String name;

        @Column(name = "surgery_date")
        private String date;

        @Column(columnDefinition = "TEXT")
        private String notes;
    }

    @Data
    @Entity
    @Table(name = "allergies")
    public static class Allergy {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private String name;
        private String severity;
        private String reaction;
    }

    @Data
    @Entity
    @Table(name = "family_histories")
    public static class FamilyHistoryItem {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private String relation;
        private String condition;
        private String onsetAge;
    }
}
