package com.mglvarella.portsandadapters.payments.infrastructure.adapters.input.rest;

import com.mglvarella.portsandadapters.payments.application.ports.input.ProcessPaymentUseCase;
import com.mglvarella.portsandadapters.payments.domain.model.Money;
import com.mglvarella.portsandadapters.payments.domain.model.Payment;
import com.mglvarella.portsandadapters.payments.infrastructure.adapters.input.dto.PaymentRequestDTO;
import com.mglvarella.portsandadapters.payments.infrastructure.adapters.input.dto.PaymentResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final ProcessPaymentUseCase processPaymentUseCase;

    @PostMapping
    public ResponseEntity<PaymentResponseDTO> create(@RequestBody PaymentRequestDTO request) {
        Money money = new Money(request.amount(), request.currency());
        Payment payment = new Payment(money);

        processPaymentUseCase.execute(payment);

        PaymentResponseDTO response = new PaymentResponseDTO(
                payment.getId(),
                payment.getMoney().amount(),
                payment.getMoney().currency(),
                payment.getStatus().name(),
                payment.getCreatedAt()
        );

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }
}
