package com.mglvarella.portsandadapters.payments.application.ports.input;

import com.mglvarella.portsandadapters.payments.domain.model.Payment;

public interface ProcessPaymentUseCase {
    void execute(Payment payment);
}
