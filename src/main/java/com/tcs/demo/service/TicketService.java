package com.tcs.demo.service;

import com.tcs.demo.entity.Ticket;
import java.util.List;

public interface TicketService {
    Ticket saveTicket(Ticket ticket);
    List<Ticket> getAllTickets();
    Ticket getTicketById(Integer id);
    void deleteTicket(Integer id);
}
