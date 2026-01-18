package com.mglvarella.portsandadapters.payments.infraestructure.adapters.output.persistance.repository;

import com.mglvarella.portsandadapters.payments.infraestructure.adapters.output.persistance.entity.PaymentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SpringDataJpaRepository extends JpaRepository<PaymentEntity, UUID> {
}
