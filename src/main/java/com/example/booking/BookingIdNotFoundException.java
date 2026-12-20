package com.example.booking;

public class BookingIdNotFoundException extends RuntimeException {
    public BookingIdNotFoundException(String message) {
        super(message);
    }
}
