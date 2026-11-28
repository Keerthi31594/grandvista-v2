package com.gv.rooms.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
public class GvApiResponse<T> {
    private int status;
    private String message;
    private T data;
    private LocalDateTime timestamp;

    public GvApiResponse(int status, String message, T data) {
        this.status = status;
        this.message = message;
        this.data = data;
        this.timestamp = LocalDateTime.now();
    }
}