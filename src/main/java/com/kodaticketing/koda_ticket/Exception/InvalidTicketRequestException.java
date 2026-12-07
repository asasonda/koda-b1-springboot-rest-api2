package com.kodaticketing.koda_ticket.Exception;

public class InvalidTicketRequestException extends RuntimeException {
    public InvalidTicketRequestException(String message) {
        super(message);
    }
}
