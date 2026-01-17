package com.mglvarella.portsandadapters.payments.domain.model;

import java.math.BigDecimal;

public record Money(BigDecimal amount, String currency) {
    public Money {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0){
            throw new IllegalArgumentException("The value can't be negative");
        }
        if (currency == null || currency.isBlank()){
            throw new IllegalArgumentException("Currency must be defined");
        }
    }
}
