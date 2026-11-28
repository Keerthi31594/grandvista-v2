package com.gv.payments.repository;

import com.gv.payments.entity.GvPayment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface GvPaymentRepository extends JpaRepository<GvPayment, Long> {
    Optional<GvPayment> findByBookingId(Long bookingId);
}