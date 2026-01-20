package com.tcs.demo.service;

import com.tcs.demo.entity.Ticket;
import com.tcs.demo.repository.TicketRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service    // ✅ VERY IMPORTANT
public class TicketServiceImpl implements TicketService {

    private final TicketRepository ticketRepository;

    public TicketServiceImpl(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    @Override
    public Ticket bookTicket(Ticket ticket) {
        ticket.setStatus("CONFIRMED");
        return ticketRepository.save(ticket);
    }

    @Override
    public Ticket getTicket(Integer id) {
        return ticketRepository.findById(id).orElseThrow();
    }

    @Override
    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }

    @Override
    public Ticket updateTicket(Integer id, Ticket ticket) {
        Ticket existing = getTicket(id);
        existing.setPassenger(ticket.getPassenger());
        existing.setTicketPrice(ticket.getTicketPrice());
        existing.setStatus(ticket.getStatus());
        return ticketRepository.save(existing);
    }

    @Override
    public String deleteTicket(Integer id) {
        ticketRepository.deleteById(id);
        return "Deleted Successfully";
    }
}
