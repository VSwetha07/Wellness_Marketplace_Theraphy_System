package com.wellness.therapy.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.List;

@Data
@Document(collection = "medical_histories")
public class MedicalHistory {
    @Id
    private String id;
    private String userEmail;
    private List<Medication> medications;
    private List<Diagnosis> diagnoses;
    private List<Surgery> surgeries;
    private List<Allergy> allergies;
    private List<FamilyHistoryItem> familyHistory;

    @Data
    public static class Medication {
        private String name;
        private String dosage;
        private String frequency;
        private String source;
    }

    @Data
    public static class Diagnosis {
        private String name;
        private String year;
        private String notes;
    }

    @Data
    public static class Surgery {
        private String name;
        private String date;
        private String notes;
    }

    @Data
    public static class Allergy {
        private String name;
        private String severity;
        private String reaction;
    }

    @Data
    public static class FamilyHistoryItem {
        private String relation;
        private String condition;
        private String onsetAge;
    }
}
