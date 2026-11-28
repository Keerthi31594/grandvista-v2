package com.gv.bookings.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@FeignClient(name = "GV-ROOMS")
public interface GvRoomClient {
    @GetMapping("/rooms/{id}")
    Map<String, Object> getRoom(@PathVariable Long id);

    @PutMapping("/rooms/{id}/availability")
    Map<String, Object> updateAvailability(@PathVariable Long id, @RequestParam int delta);
}