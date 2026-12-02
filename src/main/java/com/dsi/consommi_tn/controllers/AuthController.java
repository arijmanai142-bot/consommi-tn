package com.dsi.consommi_tn.controllers;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import com.dsi.consommi_tn.entities.User;
import com.dsi.consommi_tn.repository.UserRepository;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AuthController {

    private final UserRepository userRepository;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials) {
        String email = credentials.get("email");
        String password = credentials.get("password");

        return userRepository.findByEmail(email)
                .filter(user -> user.getPassword().equals(password)) // À remplacer par BCrypt dans un vrai projet
                .map(user -> ResponseEntity.ok(Map.of(
                        "message", "accesAutorise",
                        "id", user.getId(),
                        "nom", user.getNom(),
                        "email", user.getEmail()
                )))
                .orElse(ResponseEntity.status(401).body(Map.of("message", "Accès Refusé")));
    }
}