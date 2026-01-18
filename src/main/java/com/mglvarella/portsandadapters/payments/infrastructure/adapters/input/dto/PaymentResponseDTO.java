package com.mglvarella.portsandadapters.payments.infrastructure.adapters.input.dto;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record PaymentResponseDTO(
        UUID id,
        BigDecimal amount,
        String currency,
        String status,
        Instant createdAt
) {
}
