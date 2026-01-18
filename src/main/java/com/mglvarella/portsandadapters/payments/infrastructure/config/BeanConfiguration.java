package com.mglvarella.portsandadapters.payments.infrastructure.config;

import com.mglvarella.portsandadapters.payments.application.ports.output.PaymentGatewayPort;
import com.mglvarella.portsandadapters.payments.application.ports.output.PaymentRepositoryPort;
import com.mglvarella.portsandadapters.payments.domain.service.PaymentService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    public PaymentService processPaymentService(
            PaymentRepositoryPort repositoryPort,
            PaymentGatewayPort gatewayPort
    ) {
        return new PaymentService(gatewayPort, repositoryPort);
    }
}