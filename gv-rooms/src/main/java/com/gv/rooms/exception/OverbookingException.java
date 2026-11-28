package com.gv.rooms.exception;

public class OverbookingException extends RuntimeException {
    public OverbookingException() {
        super("Overbooking prevented");
    }
}