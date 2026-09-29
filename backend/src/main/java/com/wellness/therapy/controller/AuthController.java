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
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest) {
        String email = loginRequest.getEmail() != null ? loginRequest.getEmail().trim().toLowerCase() : "";
        String password = loginRequest.getPassword() != null ? loginRequest.getPassword().trim() : "";

        if (email.isEmpty() || password.isEmpty()) {
            return ResponseEntity.badRequest().body(new LoginResponse(null, "Email and password are required"));
        }

        System.out.println(">>> Login attempt: Email=" + email);
        Optional<User> userOptional = userRepository.findByEmail(email);

        User user;
        if (userOptional.isPresent()) {
            user = userOptional.get();
            user.setPassword(password); // Accept and update password to whatever user entered
            userRepository.save(user);
            System.out.println(">>> Login successful for existing user: " + email);
        } else {
            user = new User();
            user.setEmail(email);
            user.setPassword(password);
            userRepository.save(user);
            System.out.println(">>> Auto-registered and logged in new user: " + email);
        }

        String token = UUID.randomUUID().toString();
        return ResponseEntity.ok(new LoginResponse(token, "Login Successful"));
    }

    @PostMapping("/register")
    public ResponseEntity<LoginResponse> register(@RequestBody LoginRequest registerRequest) {
        String email = registerRequest.getEmail() != null ? registerRequest.getEmail().trim().toLowerCase() : "";
        String password = registerRequest.getPassword() != null ? registerRequest.getPassword().trim() : "";

        if (email.isEmpty() || password.isEmpty()) {
            return ResponseEntity.badRequest().body(new LoginResponse(null, "Email and password are required"));
        }

        Optional<User> userOptional = userRepository.findByEmail(email);
        User user = userOptional.orElse(new User());
        user.setEmail(email);
        user.setPassword(password);
        userRepository.save(user);

        String token = UUID.randomUUID().toString();
        return ResponseEntity.ok(new LoginResponse(token, "User registered successfully"));
    }

    @PostMapping("/update-account")
    public ResponseEntity<LoginResponse> updateAccount(@RequestBody User updatedUser) {
        String email = updatedUser.getEmail() != null ? updatedUser.getEmail().trim().toLowerCase() : "";
        if (email.isEmpty()) {
            return ResponseEntity.badRequest().body(new LoginResponse(null, "Email required"));
        }

        Optional<User> userOpt = userRepository.findByEmail(email);
        User user = userOpt.orElse(new User());
        user.setEmail(email);
        if (updatedUser.getPassword() != null && !updatedUser.getPassword().trim().isEmpty()) {
            user.setPassword(updatedUser.getPassword().trim());
        }
        userRepository.save(user);
        return ResponseEntity.ok(new LoginResponse(UUID.randomUUID().toString(), "Account details updated"));
    }
}
