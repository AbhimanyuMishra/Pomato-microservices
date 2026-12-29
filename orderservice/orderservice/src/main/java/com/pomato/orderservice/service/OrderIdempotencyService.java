package com.pomato.orderservice.service;

import com.pomato.orderservice.entity.OrderIdempotency;
import com.pomato.orderservice.dto.request.OrderIdempotencyRequest;
import com.pomato.orderservice.dto.response.OrderIdempotencyResponse;
import com.pomato.orderservice.repository.OrderIdempotencyRepository;
import java.util.List;
import java.util.UUID;
import java.time.Instant;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class OrderIdempotencyService {
    private final OrderIdempotencyRepository repository;

    public OrderIdempotencyService(OrderIdempotencyRepository repository) {
        this.repository = repository;
    }

    public OrderIdempotencyResponse create(OrderIdempotencyRequest request) {
        OrderIdempotency entity = OrderIdempotency.builder()
                .userId(request.userId())
        .idempotencyKey(request.idempotencyKey())
        .requestHash(request.requestHash())
        .orderId(request.orderId())
        .responseStatus(request.responseStatus())
        .expiresAt(request.expiresAt())
                .build();
        return toResponse(repository.save(entity));
    }

    public OrderIdempotencyResponse update(UUID id, OrderIdempotencyRequest request) {
        OrderIdempotency entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("OrderIdempotency not found: " + id));
        entity.setUserId(request.userId());
entity.setIdempotencyKey(request.idempotencyKey());
entity.setRequestHash(request.requestHash());
entity.setOrderId(request.orderId());
entity.setResponseStatus(request.responseStatus());
entity.setExpiresAt(request.expiresAt());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public OrderIdempotencyResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("OrderIdempotency not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<OrderIdempotencyResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("OrderIdempotency not found: " + id);
        }
        repository.deleteById(id);
    }

    private OrderIdempotencyResponse toResponse(OrderIdempotency entity) {
        return new OrderIdempotencyResponse(
        entity.getIdempotencyId(),
        entity.getUserId(),
        entity.getIdempotencyKey(),
        entity.getRequestHash(),
        entity.getOrderId(),
        entity.getResponseStatus(),
        entity.getCreatedAt(),
        entity.getExpiresAt()
        );
    }
}
