package com.astrix10.customerops.ticket;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
/** Raised when a ticket identifier cannot be found. */
@ResponseStatus(HttpStatus.NOT_FOUND)
public class TicketNotFoundException extends RuntimeException { public TicketNotFoundException(UUID id){super("Ticket not found: "+id);} }
