package com.kodaticketing.koda_ticket.repositories;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.kodaticketing.koda_ticket.models.Ticket;

@Repository 
public interface TicketRepository{
    List<Ticket> getAllTicket();
    Optional<Ticket> findById(long id);
    Ticket addTicket(String evenName, BigDecimal price, int availableStock);

    List<Ticket> findAfter(long afterId, int limit);
    boolean insertIfAbsent(Ticket ticket);
    Optional<Ticket> update(Ticket ticket);
    boolean deleteById(long id);
}
