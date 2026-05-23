package com.wellness.therapy.repository;

import com.wellness.therapy.model.MedicalHistory;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;

public interface MedicalHistoryRepository extends MongoRepository<MedicalHistory, String> {
    Optional<MedicalHistory> findByUserEmail(String userEmail);
}
