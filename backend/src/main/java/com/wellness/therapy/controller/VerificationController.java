package com.wellness.therapy.controller;

import com.wellness.therapy.model.PractitionerVerification;
import com.wellness.therapy.repository.PractitionerVerificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/practitioner/verify")
@CrossOrigin(origins = "*")
public class VerificationController {

    @Autowired
    private PractitionerVerificationRepository verificationRepository;

    @PostMapping
    public ResponseEntity<PractitionerVerification> submitVerification(@RequestBody PractitionerVerification verification) {
        if (verification.getUserEmail() != null) {
            Optional<PractitionerVerification> existing = verificationRepository.findByUserEmail(verification.getUserEmail());
            existing.ifPresent(v -> verification.setId(v.getId()));
        }
        verification.setStatus("Verified");
        PractitionerVerification saved = verificationRepository.save(verification);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/{email}")
    public ResponseEntity<PractitionerVerification> getVerification(@PathVariable String email) {
        return verificationRepository.findByUserEmail(email)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
