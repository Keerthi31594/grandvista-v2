package com.gv.payments.service;

import com.gv.payments.entity.GvPayment;
import com.gv.payments.repository.GvPaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GvPaymentService {
    @Autowired private GvPaymentRepository repo;

    public GvPayment process(Long bookingId, Double amount) {
        GvPayment p = new GvPayment();
        p.setBookingId(bookingId);
        p.setAmount(amount);
        p.setStatus(amount > 0 ? "SUCCESS" : "FAILED");
        p.setTransactionId("TXN" + System.currentTimeMillis());
        return repo.save(p);
    }

    public GvPayment getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Payment not found"));
    }

    public GvPayment byBooking(Long bookingId) {
        return repo.findByBookingId(bookingId)
                .orElseThrow(() -> new RuntimeException("Payment not found for booking"));
    }

    public GvPayment refund(Long id) {
        GvPayment p = getById(id);
        p.setStatus("REFUNDED");
        return repo.save(p);
    }
}