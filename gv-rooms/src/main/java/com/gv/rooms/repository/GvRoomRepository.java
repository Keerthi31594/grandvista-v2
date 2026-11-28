package com.gv.rooms.repository;

import com.gv.rooms.entity.GvRoom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface GvRoomRepository extends JpaRepository<GvRoom, Long> {
    List<GvRoom> findByHotelName(String hotelName);
    List<GvRoom> findByRoomType(String roomType);

    // NEW FEATURE: Search by hotel and max price
    @Query("SELECT r FROM GvRoom r WHERE r.hotelName LIKE %:hotel% AND r.price <= :maxPrice")
    List<GvRoom> searchByHotelAndPrice(@Param("hotel") String hotel, @Param("maxPrice") Double maxPrice);
}