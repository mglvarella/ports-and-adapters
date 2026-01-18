package com.mglvarella.portsandadapters.payments.application.ports.output;

import com.mglvarella.portsandadapters.payments.domain.model.Payment;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PaymentRepositoryPort {
    Payment save(Payment payment);
    Optional<Payment> findById(UUID id);
    List<Payment> findAll();
    void deleteById(UUID id);
}
