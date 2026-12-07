package com.kodaticketing.koda_ticket.Exception;

public class TicketRuleViolationException extends RuntimeException {
    public TicketRuleViolationException(String message) {
        super(message);
    }
}
