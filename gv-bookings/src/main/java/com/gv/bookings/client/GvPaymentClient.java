package com.gv.bookings.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@FeignClient(name = "GV-PAYMENTS")
public interface GvPaymentClient {
    @PostMapping("/payments")
    Map<String, Object> processPayment(@RequestBody Map<String, Object> req);
}