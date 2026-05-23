package com.wellness.therapy.controller;

import com.wellness.therapy.model.Profile;
import com.wellness.therapy.repository.ProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/profile")
@CrossOrigin(origins = "*")
public class ProfileController {

    @Autowired
    private ProfileRepository profileRepository;

    // Save or update profile
    @PostMapping
    public ResponseEntity<Profile> saveProfile(@RequestBody Profile profile) {
        // If a profile with this email already exists, update it
        Optional<Profile> existing = profileRepository.findByUserEmail(profile.getUserEmail());
        existing.ifPresent(p -> profile.setId(p.getId()));
        Profile saved = profileRepository.save(profile);
        return ResponseEntity.ok(saved);
    }

    // Get profile by email
    @GetMapping("/{email}")
    public ResponseEntity<Profile> getProfile(@PathVariable String email) {
        Optional<Profile> profile = profileRepository.findByUserEmail(email);
        return profile.map(ResponseEntity::ok)
                      .orElse(ResponseEntity.notFound().build());
    }
}
