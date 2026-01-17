package com.mglvarella.portsandadapters.payments.domain.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode
@Entity
public class Payment {
    @Id
    private UUID id;
    private PaymentStatus status;
    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "amount", column = @Column(name = "payment_amount")),
            @AttributeOverride(name = "currency", column = @Column(name = "payment_currency"))
    })
    private Money money;
    private Instant createdAt;

    public Payment(Money money) {
        this.id = UUID.randomUUID();
        this.money = money;
        this.createdAt = Instant.now();
    }
}
