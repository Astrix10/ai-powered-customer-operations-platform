package com.astrix10.customerops.audit;

import com.astrix10.customerops.ticket.TicketNotFoundException;
import com.astrix10.customerops.ticket.TicketRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

/** Exposes the chronological audit history for an existing ticket. */
@RestController
@RequestMapping("/api/tickets/{ticketId}/audit")
@CrossOrigin(origins = "http://localhost:5173")
public class AuditController {
    private final AuditEventRepository events;
    private final TicketRepository tickets;
    public AuditController(AuditEventRepository events, TicketRepository tickets) {
        this.events = events; this.tickets = tickets;
    }
    @GetMapping public List<AuditEvent> list(@PathVariable UUID ticketId) {
        if (!tickets.existsById(ticketId)) throw new TicketNotFoundException(ticketId);
        return events.findByTicketIdOrderByCreatedAtAsc(ticketId);
    }
}
