package com.pomato.orderservice.service;

import com.pomato.orderservice.entity.OrderItemAddons;
import com.pomato.orderservice.dto.request.OrderItemAddonsRequest;
import com.pomato.orderservice.dto.response.OrderItemAddonsResponse;
import com.pomato.orderservice.repository.OrderItemAddonsRepository;
import java.util.List;
import java.util.UUID;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class OrderItemAddonsService {
    private final OrderItemAddonsRepository repository;

    public OrderItemAddonsService(OrderItemAddonsRepository repository) {
        this.repository = repository;
    }

    public OrderItemAddonsResponse create(OrderItemAddonsRequest request) {
        OrderItemAddons entity = OrderItemAddons.builder()
                .orderItemId(request.orderItemId())
        .addonId(request.addonId())
        .addonNameSnapshot(request.addonNameSnapshot())
        .quantity(request.quantity())
        .unitPrice(request.unitPrice())
        .totalPrice(request.totalPrice())
                .build();
        return toResponse(repository.save(entity));
    }

    public OrderItemAddonsResponse update(UUID id, OrderItemAddonsRequest request) {
        OrderItemAddons entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("OrderItemAddons not found: " + id));
        entity.setOrderItemId(request.orderItemId());
entity.setAddonId(request.addonId());
entity.setAddonNameSnapshot(request.addonNameSnapshot());
entity.setQuantity(request.quantity());
entity.setUnitPrice(request.unitPrice());
entity.setTotalPrice(request.totalPrice());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public OrderItemAddonsResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("OrderItemAddons not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<OrderItemAddonsResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("OrderItemAddons not found: " + id);
        }
        repository.deleteById(id);
    }

    private OrderItemAddonsResponse toResponse(OrderItemAddons entity) {
        return new OrderItemAddonsResponse(
        entity.getOrderItemAddonId(),
        entity.getOrderItemId(),
        entity.getAddonId(),
        entity.getAddonNameSnapshot(),
        entity.getQuantity(),
        entity.getUnitPrice(),
        entity.getTotalPrice()
        );
    }
}
