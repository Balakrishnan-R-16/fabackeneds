package com.example.springapp.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.springapp.model.User;
import com.example.springapp.repository.UserRepository;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "https://florist-application-aogl.vercel.app/", allowCredentials = "true")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    // Login endpoint
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User loginRequest) {
        return userRepository.findByUsername(loginRequest.getUsername())
            .filter(user -> user.getPassword().equals(loginRequest.getPassword()))
            .map(user -> {
                Map<String, Object> response = new HashMap<>();
                response.put("success", true);
                response.put("role", user.getRole());
                response.put("username", user.getUsername());
                return ResponseEntity.ok(response);
            })
            .orElseGet(() -> ResponseEntity.status(401).body(Map.of(
                "success", false,
                "message", "Invalid credentials"
            )));
    }

    // Signup endpoint (to push data into DB via Postman)
    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody User user) {
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body(Map.of(
                "success", false,
                "message", "Username already exists"
            ));
        }
        userRepository.save(user);
        return ResponseEntity.ok(Map.of(
            "success", true,
            "message", "User created successfully!",
            "username", user.getUsername(),
            "role", user.getRole()
        ));
    }
}
