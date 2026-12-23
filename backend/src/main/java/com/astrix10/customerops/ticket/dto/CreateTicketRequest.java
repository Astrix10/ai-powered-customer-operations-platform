package com.astrix10.customerops.ticket.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** Validated payload used to create a customer ticket. */
public record CreateTicketRequest(
        @NotBlank @Size(max = 180) String subject,
        @NotBlank @Size(max = 10000) String description,
        @NotBlank @Email @Size(max = 120) String customerEmail) {
}
