package com.mglvarella.portsandadapters.payments.infrastructure.adapters.output.persistance.gateway.stripe;

import com.mglvarella.portsandadapters.payments.application.ports.output.PaymentGatewayPort;
import com.mglvarella.portsandadapters.payments.domain.model.Payment;
import com.mglvarella.portsandadapters.payments.domain.model.PaymentStatus;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentIntent;
import com.stripe.param.PaymentIntentCreateParams;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class StripePaymentAdapter implements PaymentGatewayPort {

    public StripePaymentAdapter(@Value("${stripe.api.key}") String apiKey) {
        Stripe.apiKey = apiKey;
    }

    @Override
    public PaymentStatus process(Payment payment) {
        try {
            long amountInCents = payment.getMoney().amount()
                    .multiply(new java.math.BigDecimal("100")).longValue();

            PaymentIntentCreateParams params = PaymentIntentCreateParams.builder()
                    .setAmount(amountInCents)
                    .setCurrency(payment.getMoney().currency().toLowerCase())
                    .setPaymentMethod("pm_card_visa")
                    .setConfirm(true)
                    .setAutomaticPaymentMethods(
                            PaymentIntentCreateParams.AutomaticPaymentMethods.builder()
                                    .setEnabled(true)
                                    .setAllowRedirects(PaymentIntentCreateParams.AutomaticPaymentMethods.AllowRedirects.NEVER)
                                    .build()
                    )
                    .build();

            PaymentIntent intent = PaymentIntent.create(params);

            return mapStripeStatusToDomain(intent.getStatus());

        } catch (StripeException e) {
            return PaymentStatus.REJECTED;
        }
    }

    private PaymentStatus mapStripeStatusToDomain(String stripeStatus) {
        return switch (stripeStatus) {
            case "succeeded" -> PaymentStatus.APPROVED;
            case "requires_payment_method" -> PaymentStatus.REJECTED;
            default -> PaymentStatus.PENDING;
        };
    }
}