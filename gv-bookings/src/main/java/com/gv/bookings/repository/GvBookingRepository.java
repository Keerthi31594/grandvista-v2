package com.gv.bookings.repository;

import com.gv.bookings.entity.GvBooking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
import java.util.List;

public interface GvBookingRepository extends JpaRepository<GvBooking, Long> {
    List<GvBooking> findByUserId(Long userId);

    @Query("SELECT COUNT(b) FROM GvBooking b WHERE b.roomId=:roomId " +
           "AND b.status='CONFIRMED' AND b.checkIn < :checkOut AND b.checkOut > :checkIn")
    long countOverlapping(@Param("roomId") Long roomId,
                          @Param("checkIn") LocalDate checkIn,
                          @Param("checkOut") LocalDate checkOut);
}