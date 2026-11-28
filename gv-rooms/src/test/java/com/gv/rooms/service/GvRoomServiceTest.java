package com.gv.rooms.service;

import com.gv.rooms.entity.GvRoom;
import com.gv.rooms.repository.GvRoomRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class GvRoomServiceTest {

    @Mock
    private GvRoomRepository repo;

    @InjectMocks
    private GvRoomService service;

    private GvRoom buildRoom(Long id, String hotel, double price, int availability) {
        GvRoom room = new GvRoom();
        room.setRoomId(id);
        room.setHotelName(hotel);
        room.setRoomType("Deluxe");
        room.setPrice(price);
        room.setAvailability(availability);
        return room;
    }

    // ---------- Availability / overbooking ----------

    @Test
    public void testUpdateAvailability_Success() {
        GvRoom room = new GvRoom();
        room.setRoomId(1L);
        room.setAvailability(5);

        when(repo.findById(1L)).thenReturn(Optional.of(room));
        when(repo.save(any(GvRoom.class))).thenReturn(room);

        GvRoom result = service.updateAvailability(1L, -1);

        assertEquals(4, result.getAvailability());
        verify(repo, times(1)).save(room);
    }

    @Test
    public void testUpdateAvailability_OverbookingThrowsException() {
        GvRoom room = new GvRoom();
        room.setRoomId(1L);
        room.setAvailability(0);

        when(repo.findById(1L)).thenReturn(Optional.of(room));

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            service.updateAvailability(1L, -1);
        });

        assertEquals("Overbooking prevented", exception.getMessage());
        verify(repo, never()).save(any(GvRoom.class));
    }

    @Test
    public void testUpdateAvailability_IncreaseSuccess() {
        GvRoom room = buildRoom(1L, "GrandVista Mumbai", 5000.0, 3);

        when(repo.findById(1L)).thenReturn(Optional.of(room));
        when(repo.save(any(GvRoom.class))).thenReturn(room);

        GvRoom result = service.updateAvailability(1L, 2);

        assertEquals(5, result.getAvailability());
    }

    // ---------- NEW FEATURE: search ----------

    @Test
    public void testSearch_ReturnsMatchingRooms() {
        GvRoom r1 = buildRoom(1L, "GrandVista Mumbai", 5000.0, 10);
        GvRoom r2 = buildRoom(2L, "GrandVista Delhi", 5500.0, 5);

        when(repo.searchByHotelAndPrice("GrandVista", 6000.0)).thenReturn(List.of(r1, r2));

        List<GvRoom> result = service.search("GrandVista", 6000.0);

        assertEquals(2, result.size());
        assertTrue(result.stream().allMatch(r -> r.getPrice() <= 6000.0));
        verify(repo, times(1)).searchByHotelAndPrice("GrandVista", 6000.0);
    }

    @Test
    public void testSearch_ReturnsEmptyListWhenNoMatch() {
        when(repo.searchByHotelAndPrice("Unknown", 100.0)).thenReturn(List.of());

        List<GvRoom> result = service.search("Unknown", 100.0);

        assertTrue(result.isEmpty());
    }

    // ---------- CRUD / error handling ----------

    @Test
    public void testGetById_NotFoundThrowsException() {
        when(repo.findById(99L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            service.getById(99L);
        });

        assertEquals("Room not found: 99", exception.getMessage());
    }

    @Test
    public void testUpdatePrice_Success() {
        GvRoom room = buildRoom(1L, "GrandVista Mumbai", 5000.0, 10);

        when(repo.findById(1L)).thenReturn(Optional.of(room));
        when(repo.save(any(GvRoom.class))).thenReturn(room);

        GvRoom result = service.updatePrice(1L, 4500.0);

        assertEquals(4500.0, result.getPrice());
        verify(repo, times(1)).save(room);
    }

    @Test
    public void testCreate_SavesRoom() {
        GvRoom room = buildRoom(null, "GrandVista Goa", 7000.0, 8);

        when(repo.save(room)).thenReturn(room);

        GvRoom result = service.create(room);

        assertEquals("GrandVista Goa", result.getHotelName());
        verify(repo, times(1)).save(room);
    }
}