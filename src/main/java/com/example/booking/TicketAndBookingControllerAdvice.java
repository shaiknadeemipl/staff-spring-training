package com.example.booking;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class TicketAndBookingControllerAdvice {

    @ExceptionHandler(BookingIdNotFoundException.class)
    public ResponseEntity<String> bookingIdNotFound(BookingIdNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }

    @ExceptionHandler(TicketAlreadyCancelledException.class)
    public ResponseEntity<String> ticketAlreadyCancelled(TicketAlreadyCancelledException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
    }

    //@ExceptionHandler()
}
