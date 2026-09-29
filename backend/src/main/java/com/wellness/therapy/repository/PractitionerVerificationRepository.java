package com.wellness.therapy.repository;

import com.wellness.therapy.model.PractitionerVerification;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PractitionerVerificationRepository extends JpaRepository<PractitionerVerification, Long> {
    Optional<PractitionerVerification> findByUserEmail(String userEmail);
}
