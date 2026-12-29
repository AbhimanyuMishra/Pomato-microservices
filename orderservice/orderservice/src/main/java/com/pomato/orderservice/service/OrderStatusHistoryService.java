package com.pomato.orderservice.service;

import com.pomato.orderservice.entity.OrderStatusHistory;
import com.pomato.orderservice.dto.request.OrderStatusHistoryRequest;
import com.pomato.orderservice.dto.response.OrderStatusHistoryResponse;
import com.pomato.orderservice.repository.OrderStatusHistoryRepository;
import java.util.List;
import java.util.UUID;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class OrderStatusHistoryService {
    private final OrderStatusHistoryRepository repository;

    public OrderStatusHistoryService(OrderStatusHistoryRepository repository) {
        this.repository = repository;
    }

    public OrderStatusHistoryResponse create(OrderStatusHistoryRequest request) {
        OrderStatusHistory entity = OrderStatusHistory.builder()
                .orderId(request.orderId())
        .previousStatus(request.previousStatus())
        .newStatus(request.newStatus())
        .changedBy(request.changedBy())
        .changeSource(request.changeSource())
        .reason(request.reason())
        .changedAt(request.changedAt())
                .build();
        return toResponse(repository.save(entity));
    }

    public OrderStatusHistoryResponse update(UUID id, OrderStatusHistoryRequest request) {
        OrderStatusHistory entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("OrderStatusHistory not found: " + id));
        entity.setOrderId(request.orderId());
entity.setPreviousStatus(request.previousStatus());
entity.setNewStatus(request.newStatus());
entity.setChangedBy(request.changedBy());
entity.setChangeSource(request.changeSource());
entity.setReason(request.reason());
entity.setChangedAt(request.changedAt());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public OrderStatusHistoryResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("OrderStatusHistory not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<OrderStatusHistoryResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("OrderStatusHistory not found: " + id);
        }
        repository.deleteById(id);
    }

    private OrderStatusHistoryResponse toResponse(OrderStatusHistory entity) {
        return new OrderStatusHistoryResponse(
        entity.getHistoryId(),
        entity.getOrderId(),
        entity.getPreviousStatus(),
        entity.getNewStatus(),
        entity.getChangedBy(),
        entity.getChangeSource(),
        entity.getReason(),
        entity.getChangedAt()
        );
    }
}
