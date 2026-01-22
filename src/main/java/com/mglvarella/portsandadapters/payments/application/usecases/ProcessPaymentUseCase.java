package com.mglvarella.portsandadapters.payments.application.usecases;

import com.mglvarella.portsandadapters.payments.application.ports.output.PaymentGatewayPort;
import com.mglvarella.portsandadapters.payments.application.ports.output.PaymentRepositoryPort;
import com.mglvarella.portsandadapters.payments.domain.model.Payment;

public class ProcessPaymentUseCase {
    private final PaymentGatewayPort gatewayPort;
    private final PaymentRepositoryPort repository;

    public ProcessPaymentUseCase(PaymentGatewayPort gatewayPort, PaymentRepositoryPort repository) {
        this.gatewayPort = gatewayPort;
        this.repository = repository;
    }

    public void execute(Payment payment){
        gatewayPort.process(payment);
        repository.save(payment);
    }
}
