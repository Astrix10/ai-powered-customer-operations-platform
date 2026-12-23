package com.astrix10.customerops.audit;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

/** Immutable record of an important ticket workflow event. */
@Entity
@Table(name = "audit_events", indexes = @Index(name = "idx_audit_ticket_created", columnList = "ticketId,createdAt"))
public class AuditEvent {
    @Id @GeneratedValue private UUID id;
    @Column(nullable = false) private UUID ticketId;
    @Column(nullable = false, length = 60) private String eventType;
    @Column(nullable = false, length = 120) private String actor;
    @Column(nullable = false, length = 1000) private String details;
    @Column(nullable = false, updatable = false) private Instant createdAt = Instant.now();
    protected AuditEvent() {}
    public AuditEvent(UUID ticketId, String eventType, String actor, String details) {
        this.ticketId = ticketId; this.eventType = eventType; this.actor = actor; this.details = details;
    }
    public UUID getId() { return id; }
    public UUID getTicketId() { return ticketId; }
    public String getEventType() { return eventType; }
    public String getActor() { return actor; }
    public String getDetails() { return details; }
    public Instant getCreatedAt() { return createdAt; }
}
