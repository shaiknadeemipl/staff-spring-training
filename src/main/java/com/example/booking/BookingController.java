package com.example.booking;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping("/events/{eventId}/bookings")
    public ResponseEntity<Ticket> book(@PathVariable Long eventId,
                                       @RequestBody BookingRequest request) {
        Ticket ticket = bookingService.book(eventId, request.customerEmail());
        return ResponseEntity.status(HttpStatus.CREATED).body(ticket);
    }

    // TODO: DELETE /bookings/{bookingId} -> cancel, return 204
}
