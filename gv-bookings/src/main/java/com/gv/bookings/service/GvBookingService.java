package com.gv.bookings.service;

import com.gv.bookings.client.GvPaymentClient;
import com.gv.bookings.client.GvRoomClient;
import com.gv.bookings.entity.GvBooking;
import com.gv.bookings.repository.GvBookingRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Map;

@Service
public class GvBookingService {
    @Autowired private GvBookingRepository repo;
    @Autowired private GvRoomClient roomClient;
    @Autowired private GvPaymentClient paymentClient;

    @Transactional
    public GvBooking create(GvBooking b) {
        Map<String, Object> roomResp = roomClient.getRoom(b.getRoomId());
        Map<String, Object> roomData = (Map<String, Object>) roomResp.get("data");
        if (roomData == null) throw new RuntimeException("Room not found");

        Integer avail = (Integer) roomData.get("availability");
        Double price = ((Number) roomData.get("price")).doubleValue();

        if (avail == null || avail <= 0)
            throw new RuntimeException("Overbooking prevented: no availability");

        long overlap = repo.countOverlapping(b.getRoomId(), b.getCheckIn(), b.getCheckOut());
        if (overlap > 0) throw new RuntimeException("Overbooking prevented: overlapping dates");

        long nights = ChronoUnit.DAYS.between(b.getCheckIn(), b.getCheckOut());
        if (nights <= 0) throw new RuntimeException("Invalid dates");
        b.setTotalAmount(price * nights);
        b.setStatus("PENDING");
        GvBooking saved = repo.save(b);

        Map<String, Object> payResp = paymentClient.processPayment(
                Map.of("bookingId", saved.getBookingId(), "amount", saved.getTotalAmount()));
        Map<String, Object> payData = (Map<String, Object>) payResp.get("data");
        String payStatus = (String) payData.get("status");

        if (!"SUCCESS".equals(payStatus)) {
            saved.setStatus("CANCELLED");
            repo.save(saved);
            throw new RuntimeException("Payment failed - booking cancelled");
        }

        roomClient.updateAvailability(b.getRoomId(), -1);
        saved.setStatus("CONFIRMED");
        return repo.save(saved);
    }

    public GvBooking getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Booking not found"));
    }

    public List<GvBooking> byUser(Long userId) { return repo.findByUserId(userId); }

    public GvBooking cancel(Long id) {
        GvBooking b = getById(id);
        b.setStatus("CANCELLED");
        repo.save(b);
        roomClient.updateAvailability(b.getRoomId(), +1);
        return b;
    }
}