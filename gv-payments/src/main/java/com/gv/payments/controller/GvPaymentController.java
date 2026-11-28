package com.gv.payments.controller;

import com.gv.payments.entity.GvPayment;
import com.gv.payments.service.GvPaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/payments")
public class GvPaymentController {
    @Autowired private GvPaymentService service;

    @PostMapping
    public ResponseEntity<?> process(@RequestBody Map<String, Object> req) {
        Long bookingId = Long.valueOf(req.get("bookingId").toString());
        Double amount = Double.valueOf(req.get("amount").toString());
        GvPayment p = service.process(bookingId, amount);
        return ResponseEntity.status(201)
                .body(Map.of("status", 201, "message", "Processed", "data", p));
    }

    @GetMapping("/{id}")
    public Map<String, Object> get(@PathVariable Long id) {
        return Map.of("status", 200, "data", service.getById(id));
    }

    @GetMapping("/booking/{bookingId}")
    public Map<String, Object> byBooking(@PathVariable Long bookingId) {
        return Map.of("status", 200, "data", service.byBooking(bookingId));
    }

    @PutMapping("/{id}/refund")
    public Map<String, Object> refund(@PathVariable Long id) {
        return Map.of("status", 200, "message", "Refunded", "data", service.refund(id));
    }
}