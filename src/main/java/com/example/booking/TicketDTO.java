package com.example.booking;

import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;

import java.time.Instant;

public class TicketDTO {
    private Long id;

    private Event event;

    private String customerEmail;

    private double price;

    private String status; // BOOKED or CANCELLED

    private Instant bookedAt;
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Event getEvent() { return event; }
    public void setEvent(Event event) { this.event = event; }

    public String getCustomerEmail() { return customerEmail; }
    public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Instant getBookedAt() { return bookedAt; }
    public void setBookedAt(Instant bookedAt) { this.bookedAt = bookedAt; }
}
