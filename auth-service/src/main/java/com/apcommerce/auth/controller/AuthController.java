package com.apcommerce.auth.controller;

import com.apcommerce.auth.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody Map<String, String> credentials) {
        System.out.println("=== AUTH DEBUG ===");
        System.out.println("Received credentials map: " + credentials);
        System.out.println("Map size: " + (credentials != null ? credentials.size() : "null"));
        if (credentials == null) {
            System.out.println("ERROR: credentials map is null");
            return ResponseEntity.badRequest().body(Map.of("error", "No credentials provided"));
        }
        String username = credentials.get("username");
        String password = credentials.get("password");

        String token = authService.authenticate(username, password);
        if (token != null) {
            return ResponseEntity.ok(Map.of("token", token));
        }
        return ResponseEntity.status(401)
                .body(Map.of("error", "Invalid credentials"));
    }

    @PostMapping("/validate")
    public ResponseEntity<Map<String, Object>> validateToken(@RequestBody Map<String, String> request) {
        String token = request.get("token");
        boolean isValid = authService.validateToken(token);
        return ResponseEntity.ok(Map.of("valid", isValid));
    }
}
