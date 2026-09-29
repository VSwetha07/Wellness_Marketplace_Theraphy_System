package com.wellness.therapy.repository;

import com.wellness.therapy.model.MedicalHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface MedicalHistoryRepository extends JpaRepository<MedicalHistory, Long> {
    Optional<MedicalHistory> findByUserEmail(String userEmail);
}
