package com.astrix10.customerops.audit;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

/** Read and write access for ticket audit events. */
public interface AuditEventRepository extends JpaRepository<AuditEvent, UUID> {
    List<AuditEvent> findByTicketIdOrderByCreatedAtAsc(UUID ticketId);
}
