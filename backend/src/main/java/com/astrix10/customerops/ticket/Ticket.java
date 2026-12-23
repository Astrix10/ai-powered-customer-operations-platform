package com.astrix10.customerops.ticket;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

/** Persistent customer request tracked through the operations workflow. */
@Entity
@Table(name = "tickets")
public class Ticket {
    @Id @GeneratedValue private UUID id;
    @Column(nullable = false, length = 180) private String subject;
    @Column(nullable = false, columnDefinition = "text") private String description;
    @Column(nullable = false, length = 120) private String customerEmail;
    @Column(nullable = false, length = 30) private String status = TicketStatus.OPEN.name();
    @Column(length = 30) private String priority = "MEDIUM";
    @Column(length = 40) private String category = "UNCLASSIFIED";
    @Column(length = 30) private String sentiment = "NEUTRAL";
    @Column(nullable = false, updatable = false) private Instant createdAt = Instant.now();
    @Column(nullable = false) private Instant updatedAt = Instant.now();

    protected Ticket() {}
    public Ticket(String subject, String description, String customerEmail) {
        this.subject = subject; this.description = description; this.customerEmail = customerEmail;
    }
    @PreUpdate protected void onUpdate() { updatedAt = Instant.now(); }
    public UUID getId() { return id; }
    public String getSubject() { return subject; }
    public String getDescription() { return description; }
    public String getCustomerEmail() { return customerEmail; }
    public String getStatus() { return status; }
    public String getPriority() { return priority; }
    public String getCategory() { return category; }
    public String getSentiment() { return sentiment; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
    public void setStatus(String status) { this.status = status; }
    public void applyClassification(String category, String priority, String sentiment) {
        this.category = category; this.priority = priority; this.sentiment = sentiment;
    }
}
