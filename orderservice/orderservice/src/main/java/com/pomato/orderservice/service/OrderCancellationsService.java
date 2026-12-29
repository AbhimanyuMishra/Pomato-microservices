package com.pomato.orderservice.service;

import com.pomato.orderservice.entity.OrderCancellations;
import com.pomato.orderservice.dto.request.OrderCancellationsRequest;
import com.pomato.orderservice.dto.response.OrderCancellationsResponse;
import com.pomato.orderservice.repository.OrderCancellationsRepository;
import java.util.List;
import java.util.UUID;
import java.time.Instant;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class OrderCancellationsService {
    private final OrderCancellationsRepository repository;

    public OrderCancellationsService(OrderCancellationsRepository repository) {
        this.repository = repository;
    }

    public OrderCancellationsResponse create(OrderCancellationsRequest request) {
        OrderCancellations entity = OrderCancellations.builder()
                .orderId(request.orderId())
        .cancelledBy(request.cancelledBy())
        .cancellationReason(request.cancellationReason())
        .cancellationDescription(request.cancellationDescription())
        .cancellationStatus(request.cancellationStatus())
        .cancellationFee(request.cancellationFee())
        .refundRequired(request.refundRequired())
                .build();
        return toResponse(repository.save(entity));
    }

    public OrderCancellationsResponse update(UUID id, OrderCancellationsRequest request) {
        OrderCancellations entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("OrderCancellations not found: " + id));
        entity.setOrderId(request.orderId());
entity.setCancelledBy(request.cancelledBy());
entity.setCancellationReason(request.cancellationReason());
entity.setCancellationDescription(request.cancellationDescription());
entity.setCancellationStatus(request.cancellationStatus());
entity.setCancellationFee(request.cancellationFee());
entity.setRefundRequired(request.refundRequired());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public OrderCancellationsResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("OrderCancellations not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<OrderCancellationsResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("OrderCancellations not found: " + id);
        }
        repository.deleteById(id);
    }

    private OrderCancellationsResponse toResponse(OrderCancellations entity) {
        return new OrderCancellationsResponse(
        entity.getCancellationId(),
        entity.getOrderId(),
        entity.getCancelledBy(),
        entity.getCancellationReason(),
        entity.getCancellationDescription(),
        entity.getCancellationStatus(),
        entity.getCancellationFee(),
        entity.getRefundRequired(),
        entity.getCreatedAt()
        );
    }
}
