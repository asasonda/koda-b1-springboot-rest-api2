package com.kodaticketing.koda_ticket.repositories;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.atomic.AtomicLong;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.kodaticketing.koda_ticket.models.Ticket;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Repository 
public class InMemoryTicketRepository implements TicketRepository {
    private final Logger log = LoggerFactory.getLogger(InMemoryTicketRepository.class);

    // private final ConcurrentMap<Long, Ticket> tickets = new ConcurrentHashMap<>(
    //     Map.of(
    //         1L, new Ticket(1, "Konser Nyanyi", new BigDecimal("82000"), 40)
    //     )
    // );

    private final ConcurrentNavigableMap<Long, Ticket> tickets = new ConcurrentSkipListMap<>(
        Map.of(
            1L, new Ticket(1, "Konser Nyanyi", new BigDecimal("82000"), 40),
            2L, new Ticket(2, "Konser Ucup", new BigDecimal("41500"), 95)
        )
    );

    private final AtomicLong lastId = new AtomicLong(tickets.lastKey());

    @PostConstruct 
    void initSeedData(){
        log.info("Ticketing repository di initialization", tickets.size());
    }

    @PreDestroy
    public void shutDown(){
        log.info("Ticket dihentikan");
    }

    @Override
    public List<Ticket> getAllTicket() {
       return tickets.values().stream().toList();
    }

    @Override
    public Optional<Ticket> findById(long id) {
        return Optional.ofNullable(tickets.get(id));
    }

    @Override
    public Ticket addTicket(String evenName, BigDecimal price, int availableStock) { 
        // return tickets.putIfAbsent(ticket.id(), ticket) == null;
        Ticket ticket;
        do{
            long id = lastId.incrementAndGet();
            ticket = new Ticket(id, evenName, price, availableStock);

        } while(!insertIfAbsent(ticket));

        return  ticket;
    }

    @Override
    public List<Ticket> findAfter(long afterId, int limit) {
        if(afterId < 0 || limit > 101 || limit < 0){
            throw new IllegalArgumentException("Invalid pagination parameter");
        }

        return tickets.tailMap(afterId, false).values().stream().limit(5).toList();
    }

    @Override
    public boolean insertIfAbsent(Ticket ticket) {
        Objects.requireNonNull(ticket, "Tikect is required");

        boolean inserted = tickets.putIfAbsent(ticket.id(), ticket) == null;

        if(inserted){
            lastId.accumulateAndGet(ticket.id(), Math::max);
        }
        return  inserted;
    }

    @Override
    public boolean deleteById(long id) {
        return tickets.remove(id) != null;
    }

    @Override
    public Optional<Ticket> update(Ticket ticket) {
        Objects.requireNonNull(ticket, "Ticket is Required");

        Ticket previous = tickets.replace(ticket.id(), ticket);
        return  previous == null ? Optional.empty() : Optional.of(ticket);
    }
    
}
