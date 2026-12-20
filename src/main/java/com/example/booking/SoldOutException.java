package com.example.booking;

public class SoldOutException extends RuntimeException {

    public SoldOutException(Long eventId) {
        super("Event " + eventId + " is sold out");
    }
}
