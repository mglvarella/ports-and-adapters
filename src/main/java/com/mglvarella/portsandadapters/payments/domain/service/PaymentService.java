package com.mglvarella.portsandadapters.payments.domain.service;

import com.mglvarella.portsandadapters.payments.application.ports.input.ProcessPaymentUseCase;
import com.mglvarella.portsandadapters.payments.application.ports.output.PaymentGatewayPort;
import com.mglvarella.portsandadapters.payments.application.ports.output.PaymentRepositoryPort;
import com.mglvarella.portsandadapters.payments.domain.model.Payment;

public class PaymentService implements ProcessPaymentUseCase {

    private final PaymentGatewayPort gatewayPort;
    private final PaymentRepositoryPort repository;

    public PaymentService(PaymentGatewayPort gatewayPort, PaymentRepositoryPort repository) {
        this.gatewayPort = gatewayPort;
        this.repository = repository;
    }

    @Override
    public void execute(Payment payment){
        gatewayPort.process(payment);
        repository.save(payment);
    }
}
