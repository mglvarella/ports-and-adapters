package com.mglvarella.portsandadapters.payments.domain.model;

import com.mglvarella.portsandadapters.payments.application.ports.input.ProcessPaymentUseCase;
import com.mglvarella.portsandadapters.payments.application.ports.output.PaymentRepositoryPort;

public class PaymentService implements ProcessPaymentUseCase {

    private final PaymentRepositoryPort repository;

    public PaymentService(PaymentRepositoryPort repository) {
        this.repository = repository;
    }

    @Override
    public void execute(Payment payment){
        repository.save(payment);
    }
}
