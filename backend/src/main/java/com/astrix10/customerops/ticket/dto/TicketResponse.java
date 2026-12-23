package com.astrix10.customerops.ticket.dto;

import com.astrix10.customerops.ticket.Ticket;
import java.time.Instant;
import java.util.UUID;

/** API representation of a customer ticket. */
public record TicketResponse(
        UUID id,
        String subject,
        String description,
        String customerEmail,
        String status,
        String priority,
        String category,
        Instant createdAt) {

    /** Maps the persistence entity to the public API representation. */
    public static TicketResponse from(Ticket ticket) {
        return new TicketResponse(ticket.getId(), ticket.getSubject(), ticket.getDescription(),
                ticket.getCustomerEmail(), ticket.getStatus(), ticket.getPriority(),
                ticket.getCategory(), ticket.getCreatedAt());
    }
}
