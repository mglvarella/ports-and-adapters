package com.mglvarella.portsandadapters.payments.infrastructure.adapters.output.persistence.mapper;

import com.mglvarella.portsandadapters.payments.domain.model.Payment;
import com.mglvarella.portsandadapters.payments.infrastructure.adapters.output.persistence.entity.PaymentEntity;
import org.springframework.stereotype.Component;

@Component
public class PaymentMapper {
    public Payment toDomain(PaymentEntity entity) {
        return new Payment(entity.getId(), entity.getMoney(), entity.getStatus(), entity.getCreatedAt());
    }

    public PaymentEntity toEntity(Payment domain) {
        PaymentEntity entity = new PaymentEntity();
        entity.setId(domain.getId());
        entity.setMoney(domain.getMoney());
        entity.setStatus(domain.getStatus());
        entity.setCreatedAt(domain.getCreatedAt());
        return entity;
    }
}
