package com.mglvarella.portsandadapters.payments.infrastructure.config;

import com.mglvarella.portsandadapters.payments.application.usecases.ProcessPaymentUseCase;
import com.mglvarella.portsandadapters.payments.application.ports.output.PaymentGatewayPort;
import com.mglvarella.portsandadapters.payments.application.ports.output.PaymentRepositoryPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    public ProcessPaymentUseCase processPaymentUseCase(
            PaymentRepositoryPort repositoryPort,
            PaymentGatewayPort gatewayPort
    ) {
        return new ProcessPaymentUseCase(gatewayPort, repositoryPort);
    }
}