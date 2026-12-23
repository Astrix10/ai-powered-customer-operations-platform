package com.astrix10.customerops.ticket;

import com.astrix10.customerops.ticket.dto.CreateTicketRequest;
import com.astrix10.customerops.ticket.dto.TicketResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

/** Coordinates ticket business rules and persistence operations. */
@Service
@Transactional
public class TicketService {
    private final TicketRepository repository;

    public TicketService(TicketRepository repository) {
        this.repository = repository;
    }

    /** Creates a new ticket in the OPEN state. */
    public TicketResponse create(CreateTicketRequest request) {
        Ticket ticket = new Ticket(request.subject().trim(), request.description().trim(),
                request.customerEmail().trim().toLowerCase(Locale.ROOT));
        return TicketResponse.from(repository.save(ticket));
    }

    /** Returns tickets, optionally filtered by lifecycle status and subject text. */
    @Transactional(readOnly = true)
    public List<TicketResponse> findAll(String status, String search) {
        return repository.findAll().stream()
                .filter(ticket -> status == null || status.isBlank()
                        || ticket.getStatus().equalsIgnoreCase(status))
                .filter(ticket -> search == null || search.isBlank()
                        || ticket.getSubject().toLowerCase(Locale.ROOT)
                                .contains(search.trim().toLowerCase(Locale.ROOT)))
                .map(TicketResponse::from)
                .toList();
    }

    /** Finds one ticket or raises a domain-specific not-found exception. */
    @Transactional(readOnly = true)
    public TicketResponse findById(UUID id) {
        return TicketResponse.from(getEntity(id));
    }

    /** Applies a validated ticket status transition. */
    public TicketResponse updateStatus(UUID id, TicketStatus status) {
        Ticket ticket = getEntity(id);
        ticket.setStatus(status.name());
        return TicketResponse.from(repository.save(ticket));
    }

    private Ticket getEntity(UUID id) {
        return repository.findById(id).orElseThrow(() -> new TicketNotFoundException(id));
    }
}
