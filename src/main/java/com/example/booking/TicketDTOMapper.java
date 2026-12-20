package com.example.booking;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class TicketDTOMapper {

    @Autowired
    private ObjectMapper objectMapper;

    public TicketDTO convertTicketEntityToDTO(Ticket ticket)
    {
        return objectMapper.convertValue(ticket, TicketDTO.class);
    }
}
