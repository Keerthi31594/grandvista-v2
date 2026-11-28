package com.gv.rooms.service;

import com.gv.rooms.entity.GvRoom;
import com.gv.rooms.exception.OverbookingException;
import com.gv.rooms.exception.RoomNotFoundException;
import com.gv.rooms.repository.GvRoomRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GvRoomService {
    @Autowired private GvRoomRepository repo;

    public List<GvRoom> getAll() { return repo.findAll(); }

    public GvRoom getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RoomNotFoundException(id));
    }

    public GvRoom create(GvRoom room) { return repo.save(room); }

    public GvRoom update(Long id, GvRoom updated) {
        GvRoom r = getById(id);
        r.setHotelName(updated.getHotelName());
        r.setRoomType(updated.getRoomType());
        r.setPrice(updated.getPrice());
        r.setAvailability(updated.getAvailability());
        return repo.save(r);
    }

    public void delete(Long id) { repo.deleteById(id); }

    @Transactional
    public GvRoom updateAvailability(Long id, int delta) {
        GvRoom r = getById(id);
        if (r.getAvailability() + delta < 0)
            throw new OverbookingException();
        r.setAvailability(r.getAvailability() + delta);
        return repo.save(r);
    }

    public GvRoom updatePrice(Long id, Double price) {
        GvRoom r = getById(id);
        r.setPrice(price);
        return repo.save(r);
    }

    // NEW FEATURE: Search by hotel name and max price
    public List<GvRoom> search(String hotel, Double maxPrice) {
        return repo.searchByHotelAndPrice(hotel, maxPrice);
    }
}