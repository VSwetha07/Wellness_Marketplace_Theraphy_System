package com.wellness.therapy.controller;

import com.wellness.therapy.model.MedicalHistory;
import com.wellness.therapy.repository.MedicalHistoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/medical-history")
@CrossOrigin(origins = "*")
public class MedicalHistoryController {

    @Autowired
    private MedicalHistoryRepository medicalHistoryRepository;

    @GetMapping
    public ResponseEntity<MedicalHistory> getMedicalHistory(@RequestParam String email) {
        Optional<MedicalHistory> historyOpt = medicalHistoryRepository.findByUserEmail(email);
        return historyOpt.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<MedicalHistory> saveMedicalHistory(@RequestBody MedicalHistory medicalHistory) {
        Optional<MedicalHistory> existing = medicalHistoryRepository.findByUserEmail(medicalHistory.getUserEmail());
        existing.ifPresent(h -> medicalHistory.setId(h.getId()));
        MedicalHistory saved = medicalHistoryRepository.save(medicalHistory);
        return ResponseEntity.ok(saved);
    }
}
