package com.gv.rooms.controller;

import com.gv.rooms.dto.GvApiResponse;
import com.gv.rooms.entity.GvRoom;
import com.gv.rooms.service.GvRoomService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/rooms")
public class GvRoomController {
    @Autowired private GvRoomService service;

    @GetMapping
    public GvApiResponse<List<GvRoom>> getAll() {
        return new GvApiResponse<>(200, "OK", service.getAll());
    }

    @GetMapping("/{id}")
    public GvApiResponse<GvRoom> getById(@PathVariable Long id) {
        return new GvApiResponse<>(200, "OK", service.getById(id));
    }

    @PostMapping
    public ResponseEntity<GvApiResponse<GvRoom>> create(@Valid @RequestBody GvRoom room) {
        return ResponseEntity.status(201)
                .body(new GvApiResponse<>(201, "Created", service.create(room)));
    }

    @PutMapping("/{id}")
    public GvApiResponse<GvRoom> update(@PathVariable Long id, @Valid @RequestBody GvRoom room) {
        return new GvApiResponse<>(200, "Updated", service.update(id, room));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/price")
    public GvApiResponse<GvRoom> updatePrice(@PathVariable Long id, @RequestParam Double price) {
        return new GvApiResponse<>(200, "Price updated", service.updatePrice(id, price));
    }

    @PutMapping("/{id}/availability")
    public GvApiResponse<GvRoom> updateAvail(@PathVariable Long id, @RequestParam int delta) {
        return new GvApiResponse<>(200, "Availability updated", service.updateAvailability(id, delta));
    }

    // NEW FEATURE: Search by hotel name and max price
    @GetMapping("/search")
    public GvApiResponse<List<GvRoom>> search(@RequestParam String hotel, @RequestParam Double maxPrice) {
        return new GvApiResponse<>(200, "Search results", service.search(hotel, maxPrice));
    }
}