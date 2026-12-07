package com.kodaticketing.koda_ticket.models;

import java.util.List;

import jakarta.persistence.Entity;

@Entity 
public record TicketPage(List<Ticket> items, Long nextCursor) {
    public TicketPage{
        items = items == null ? List.of() : List.copyOf(items);
    }

    public boolean hasMore(){
        return nextCursor != null;
    }
}
