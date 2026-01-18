package com.mglvarella.portsandadapters.payments.infrastructure.adapters.input.dto;

import java.math.BigDecimal;

public record PaymentRequestDTO(
        BigDecimal amount,
        String currency
) {}
