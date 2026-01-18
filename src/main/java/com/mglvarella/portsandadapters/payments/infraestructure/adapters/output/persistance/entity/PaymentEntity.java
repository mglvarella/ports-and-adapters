package com.mglvarella.portsandadapters.payments.infraestructure.adapters.output.persistance.entity;

import com.mglvarella.portsandadapters.payments.domain.model.Money;
import com.mglvarella.portsandadapters.payments.domain.model.PaymentStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode
@Entity
public class PaymentEntity {
    @Id
    private UUID id;
    @Enumerated(EnumType.STRING)
    private PaymentStatus status;
    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "amount", column = @Column(name = "payment_amount")),
            @AttributeOverride(name = "currency", column = @Column(name = "payment_currency"))
    })
    private Money money;
    private Instant createdAt;
}
