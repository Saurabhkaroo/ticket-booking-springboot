package com.tcs.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tcs.demo.entity.Ticket;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
}
