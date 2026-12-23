package com.astrix10.customerops.ticket;

import com.astrix10.customerops.ticket.dto.CreateTicketRequest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;
import java.util.UUID;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/** Unit tests for ticket business rules. */
@ExtendWith(MockitoExtension.class)
class TicketServiceTest {
    @Mock private TicketRepository repository;
    @InjectMocks private TicketService service;

    @Test
    void createNormalizesCustomerEmailAndCreatesOpenTicket() {
        when(repository.save(any(Ticket.class))).thenAnswer(invocation -> invocation.getArgument(0));
        var response = service.create(new CreateTicketRequest(" Refund ", " Charged twice ", "USER@EXAMPLE.COM"));
        assertThat(response.customerEmail()).isEqualTo("user@example.com");
        assertThat(response.status()).isEqualTo("OPEN");
        assertThat(response.subject()).isEqualTo("Refund");
    }

    @Test
    void updateStatusChangesExistingTicket() {
        UUID id = UUID.randomUUID();
        Ticket ticket = new Ticket("Login issue", "Cannot sign in", "user@example.com");
        when(repository.findById(id)).thenReturn(Optional.of(ticket));
        when(repository.save(ticket)).thenReturn(ticket);
        var response = service.updateStatus(id, TicketStatus.IN_PROGRESS);
        assertThat(response.status()).isEqualTo("IN_PROGRESS");
    }
}
