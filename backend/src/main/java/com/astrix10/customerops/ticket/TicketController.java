package com.astrix10.customerops.ticket;

import com.astrix10.customerops.ticket.dto.CreateTicketRequest;
import com.astrix10.customerops.ticket.dto.PagedResponse;
import com.astrix10.customerops.ticket.dto.TicketResponse;
import com.astrix10.customerops.ticket.dto.UpdateTicketStatusRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

/** Exposes validated ticket intake, search, pagination and lifecycle operations. */
@RestController
@RequestMapping("/api/tickets")
@CrossOrigin(origins = "http://localhost:5173")
public class TicketController {
    private final TicketService service;
    public TicketController(TicketService service) { this.service = service; }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public TicketResponse create(@Valid @RequestBody CreateTicketRequest request) { return service.create(request); }

    @GetMapping
    public PagedResponse<TicketResponse> list(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String search,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "DESC") String direction) {
        return service.findAll(status, search, page, size, sortBy, direction);
    }

    @GetMapping("/{id}") public TicketResponse get(@PathVariable UUID id) { return service.findById(id); }

    @PatchMapping("/{id}/status")
    public TicketResponse updateStatus(@PathVariable UUID id,
            @Valid @RequestBody UpdateTicketStatusRequest request) {
        return service.updateStatus(id, request.status());
    }
}
