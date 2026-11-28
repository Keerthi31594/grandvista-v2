package com.gv.bookings.controller;

import com.gv.bookings.entity.GvBooking;
import com.gv.bookings.service.GvBookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/bookings")
public class GvBookingController {
    @Autowired private GvBookingService service;

    @PostMapping
    public ResponseEntity<?> create(@RequestBody GvBooking b) {
        try {
            GvBooking saved = service.create(b);
            return ResponseEntity.status(201)
                    .body(Map.of("status", 201, "message", "Booking confirmed", "data", saved));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/{id}")
    public Map<String, Object> get(@PathVariable Long id) {
        return Map.of("status", 200, "data", service.getById(id));
    }

    @GetMapping("/user/{userId}")
    public Map<String, Object> byUser(@PathVariable Long userId) {
        return Map.of("status", 200, "data", service.byUser(userId));
    }

    @PutMapping("/{id}/cancel")
    public Map<String, Object> cancel(@PathVariable Long id) {
        return Map.of("status", 200, "message", "Cancelled", "data", service.cancel(id));
    }
}