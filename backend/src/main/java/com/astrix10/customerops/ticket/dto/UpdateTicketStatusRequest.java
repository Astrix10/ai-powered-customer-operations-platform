package com.astrix10.customerops.ticket.dto;

import com.astrix10.customerops.ticket.TicketStatus;
import jakarta.validation.constraints.NotNull;

/** Request to transition a ticket to a supported lifecycle state. */
public record UpdateTicketStatusRequest(@NotNull TicketStatus status) {
}
