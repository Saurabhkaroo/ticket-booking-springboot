package com.tcs.demo.service;

import com.tcs.demo.entity.Ticket;
import java.util.List;

public interface TicketService {

    Ticket bookTicket(Ticket ticket);
    Ticket getTicket(Integer id);
    List<Ticket> getAllTickets();
    Ticket updateTicket(Integer id, Ticket ticket);
    String deleteTicket(Integer id);
}
