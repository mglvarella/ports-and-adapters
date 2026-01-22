package com.mglvarella.portsandadapters.payments.infrastructure.adapters.output.persistence.repository;

import com.mglvarella.portsandadapters.payments.infrastructure.adapters.output.persistence.entity.PaymentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SpringDataJpaRepository extends JpaRepository<PaymentEntity, UUID> {
}
