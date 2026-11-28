package com.gv.rooms.repository;

import com.gv.rooms.entity.GvRoom;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface GvRoomRepository extends JpaRepository<GvRoom, Long> {
    List<GvRoom> findByHotelName(String hotelName);
    List<GvRoom> findByRoomType(String roomType);
}