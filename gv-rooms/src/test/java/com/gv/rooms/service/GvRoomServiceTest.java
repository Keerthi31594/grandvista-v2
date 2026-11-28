package com.gv.rooms.service;

import com.gv.rooms.entity.GvRoom;
import com.gv.rooms.repository.GvRoomRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class GvRoomServiceTest {

    @Mock
    private GvRoomRepository repo;

    @InjectMocks
    private GvRoomService service;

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
}