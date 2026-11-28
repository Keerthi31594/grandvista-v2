package com.gv.rooms.exception;

import com.gv.rooms.dto.GvApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RoomNotFoundException.class)
    public ResponseEntity<GvApiResponse<Void>> handleNotFound(RoomNotFoundException ex) {
        return ResponseEntity.status(404)
                .body(new GvApiResponse<>(404, ex.getMessage(), null));
    }

    @ExceptionHandler(OverbookingException.class)
    public ResponseEntity<GvApiResponse<Void>> handleOverbooking(OverbookingException ex) {
        return ResponseEntity.status(409)
                .body(new GvApiResponse<>(409, ex.getMessage(), null));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<GvApiResponse<Void>> handleValidation(MethodArgumentNotValidException ex) {
        String msg = ex.getBindingResult().getFieldErrors().stream()
                .map(e -> e.getField() + ": " + e.getDefaultMessage())
                .findFirst().orElse("Validation failed");
        return ResponseEntity.status(400)
                .body(new GvApiResponse<>(400, msg, null));
    }
}