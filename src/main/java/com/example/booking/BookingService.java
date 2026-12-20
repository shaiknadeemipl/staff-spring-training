package com.example.booking;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookingService {

    @Autowired
    private EventService eventService;

    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private TicketDTOMapper ticketDTOMapper;

    @Transactional
    public TicketDTO book(Long eventId, String customerEmail) {
        Event event = eventService.findById(eventId);
        if (event.getSeatsAvailable() <= 0) {
            throw new SoldOutException(eventId);
        }
        event.setSeatsAvailable(event.getSeatsAvailable() - 1);

        Ticket ticket = new Ticket();
        ticket.setEvent(event);
        ticket.setCustomerEmail(customerEmail);
        ticket.setPrice(event.getTicketPrice());
        ticket.setStatus(String.valueOf(TicketStatus.BOOKED));
        return ticketDTOMapper.convertTicketEntityToDTO(ticketRepository.save(ticket));
    }

    // TODO: cancelBooking(Long bookingId)

    @Transactional
    public void cancelBooking(Long bookingId) {
        Ticket ticket = ticketRepository.findById(bookingId).orElseThrow(()-> new BookingIdNotFoundException("Booking with id "+bookingId+"not found"));
        if(ticket.getStatus().equals(String.valueOf(TicketStatus.CANCELLED))) {
            throw new TicketAlreadyCancelledException("Ticket already cancelled for booking with id "+bookingId);
        }
        Event event= ticket.getEvent();
        event.setSeatsAvailable(event.getSeatsAvailable() + 1);
        ticket.setStatus(String.valueOf(TicketStatus.CANCELLED));
        ticketRepository.save(ticket);
    }
}
