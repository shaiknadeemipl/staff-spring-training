package com.example.booking;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping("/events/{eventId}/bookings")
    public ResponseEntity<TicketDTO> book(@PathVariable Long eventId,
                                       @RequestBody @Valid BookingRequest request) {
        TicketDTO ticket = bookingService.book(eventId, request.customerEmail());

        return ResponseEntity.status(HttpStatus.CREATED).body(ticket);
    }

    // TODO: DELETE /bookings/{bookingId} -> cancel, return 204

    @DeleteMapping("/bookings/{bookingId}")
    public ResponseEntity<String> cancelBooking(@PathVariable Long bookingId) {
        bookingService.cancelBooking(bookingId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body("The booking has been cancelled"+bookingId);
    }
}
