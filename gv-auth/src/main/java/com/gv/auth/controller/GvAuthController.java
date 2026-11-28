package com.gv.auth.controller;

import com.gv.auth.entity.GvUser;
import com.gv.auth.service.GvAuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class GvAuthController {
    @Autowired private GvAuthService service;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody GvUser user) {
        GvUser saved = service.register(user);
        saved.setPassword(null);
        return ResponseEntity.status(201).body(Map.of("message", "Registered", "user", saved));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> req) {
        String token = service.login(req.get("username"), req.get("password"));
        return ResponseEntity.ok(Map.of("token", token));
    }

    @GetMapping("/validate")
    public ResponseEntity<?> validate(@RequestParam String token) {
        try { return ResponseEntity.ok(service.validate(token)); } 
        catch (Exception e) { return ResponseEntity.status(401).body(Map.of("error", "Invalid token")); }
    }
}