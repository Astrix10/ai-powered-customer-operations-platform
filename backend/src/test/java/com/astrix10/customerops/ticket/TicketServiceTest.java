package com.astrix10.customerops.ticket;

import com.astrix10.customerops.ai.AiClassificationClient;
import com.astrix10.customerops.audit.AuditEventRepository;
import com.astrix10.customerops.ticket.dto.CreateTicketRequest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;
import java.util.List;
import java.util.UUID;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/** Unit tests for ticket creation, AI fallback and lifecycle behavior. */
@ExtendWith(MockitoExtension.class)
class TicketServiceTest {
    @Mock private TicketRepository repository;
    @Mock private AuditEventRepository auditRepository;
    @Mock private AiClassificationClient aiClient;
    @InjectMocks private TicketService service;

    @Test void createNormalizesEmailAndStoresAiClassification() {
        when(repository.save(any(Ticket.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(aiClient.classify(any(), any())).thenReturn(new AiClassificationClient.ClassificationResult(
                "BILLING", "HIGH", "NEGATIVE", List.of("Review invoice"), true, "test-model"));
        var response = service.create(new CreateTicketRequest(" Refund ", " Charged twice ", "USER@EXAMPLE.COM"));
        assertThat(response.customerEmail()).isEqualTo("user@example.com");
        assertThat(response.category()).isEqualTo("BILLING");
        assertThat(response.priority()).isEqualTo("HIGH");
        verify(auditRepository, times(2)).save(any());
    }

    @Test void createStillPersistsTicketWhenAiServiceIsUnavailable() {
        when(repository.save(any(Ticket.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(aiClient.classify(any(), any())).thenThrow(new RuntimeException("AI unavailable"));
        var response = service.create(new CreateTicketRequest("Help", "Need assistance", "a@example.com"));
        // UUID generation belongs to the JPA persistence lifecycle and is not simulated by this unit-test mock.
        assertThat(response.category()).isEqualTo("UNCLASSIFIED");
        assertThat(response.priority()).isEqualTo("MEDIUM");
        verify(repository, times(2)).save(any(Ticket.class));
        verify(auditRepository).save(argThat(event -> event.getEventType().equals("AI_CLASSIFICATION_FAILED")));
    }

    @Test void updateStatusRecordsAnAuditEvent() {
        UUID id = UUID.randomUUID();
        Ticket ticket = new Ticket("Login issue", "Cannot sign in", "user@example.com");
        when(repository.findById(id)).thenReturn(Optional.of(ticket));
        when(repository.save(ticket)).thenReturn(ticket);
        var response = service.updateStatus(id, TicketStatus.IN_PROGRESS);
        assertThat(response.status()).isEqualTo("IN_PROGRESS");
        verify(auditRepository).save(argThat(event -> event.getEventType().equals("STATUS_CHANGED")));
    }
}
