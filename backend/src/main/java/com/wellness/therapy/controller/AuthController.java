package com.wellness.therapy.controller;

import com.wellness.therapy.model.LoginRequest;
import com.wellness.therapy.model.LoginResponse;
import com.wellness.therapy.model.User;
import com.wellness.therapy.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*") // Or configure properly depending on your CorsConfig
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest) {
        System.out.println(">>> Login attempt: Email=" + loginRequest.getEmail() + ", Password=" + loginRequest.getPassword());
        Optional<User> userOptional = userRepository.findByEmail(loginRequest.getEmail());

        if (userOptional.isPresent()) {
            User user = userOptional.get();
            System.out.println(">>> User found in DB. Password in DB=" + user.getPassword());
            // In a real application, you'd encode passwords. This checks plain text for now.
            if (user.getPassword().equals(loginRequest.getPassword())) {
                String dummyToken = UUID.randomUUID().toString();
                System.out.println(">>> Login successful for: " + loginRequest.getEmail());
                return ResponseEntity.ok(new LoginResponse(dummyToken, "Login Successful"));
            } else {
                System.out.println(">>> Password mismatch for: " + loginRequest.getEmail());
            }
        } else {
            System.out.println(">>> User not found in DB: " + loginRequest.getEmail());
        }
        
        return ResponseEntity.status(401).body(new LoginResponse(null, "Invalid email or password"));
    }
}
