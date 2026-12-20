package com.example.booking;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookingService {

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private TicketRepository ticketRepository;

    public Ticket book(Long eventId, String customerEmail) {
        Event event = eventRepository.findById(eventId).get();
        if (event.getSeatsAvailable() <= 0) {
            throw new SoldOutException(eventId);
        }
        event.setSeatsAvailable(event.getSeatsAvailable() - 1);

        Ticket ticket = new Ticket();
        ticket.setEvent(event);
        ticket.setCustomerEmail(customerEmail);
        ticket.setPrice(event.getTicketPrice());
        ticket.setStatus("BOOKED");
        return ticketRepository.save(ticket);
    }

    // TODO: cancelBooking(Long bookingId)
}
