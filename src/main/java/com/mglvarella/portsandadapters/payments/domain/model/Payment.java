package com.mglvarella.portsandadapters.payments.domain.model;

import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@EqualsAndHashCode
public class Payment {
    private UUID id;
    private PaymentStatus status;
    private Money money;
    private Instant createdAt;

    public Payment(Money money) {
        this.id = UUID.randomUUID();
        this.money = money;
        this.status = PaymentStatus.PENDING;
        this.createdAt = Instant.now();
    }

    public Payment(UUID id, Money money, PaymentStatus status, Instant createdAt) {
        this.id = id;
        this.money = money;
        this.status = status;
        this.createdAt = createdAt;
    }
}
