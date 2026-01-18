package com.mglvarella.portsandadapters.payments.application.ports.output;

import com.mglvarella.portsandadapters.payments.domain.model.Payment;
import com.mglvarella.portsandadapters.payments.domain.model.PaymentStatus;

public interface PaymentGatewayPort {
    PaymentStatus process(Payment payment);
}
