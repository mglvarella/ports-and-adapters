package com.mglvarella.portsandadapters.payments.infrastructure.adapters.output.persistence;

import com.mglvarella.portsandadapters.payments.application.ports.output.PaymentRepositoryPort;
import com.mglvarella.portsandadapters.payments.domain.model.Payment;
import com.mglvarella.portsandadapters.payments.infrastructure.adapters.output.persistence.entity.PaymentEntity;
import com.mglvarella.portsandadapters.payments.infrastructure.adapters.output.persistence.mapper.PaymentMapper;
import com.mglvarella.portsandadapters.payments.infrastructure.adapters.output.persistence.repository.SpringDataJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class JpaPaymentRepositoryAdapter implements PaymentRepositoryPort { // Use implements

    private final SpringDataJpaRepository jpaRepository;
    private final PaymentMapper mapper;

    @Override
    public Payment save(Payment payment) {
        PaymentEntity entity = mapper.toEntity(payment);

        PaymentEntity savedEntity = jpaRepository.save(entity);

        return mapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Payment> findById(UUID id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public void deleteById(UUID id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public List<Payment> findAll(){
        return jpaRepository.findAll()
                .stream()
                .map(mapper::toDomain)
                .toList();
    }
}
