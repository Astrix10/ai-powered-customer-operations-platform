package com.astrix10.customerops.ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;
/** Data access for customer tickets. */
public interface TicketRepository extends JpaRepository<Ticket,UUID> {}
