package com.pomato.orderservice.service;

import com.pomato.orderservice.entity.OrderItems;
import com.pomato.orderservice.dto.request.OrderItemsRequest;
import com.pomato.orderservice.dto.response.OrderItemsResponse;
import com.pomato.orderservice.repository.OrderItemsRepository;
import java.util.List;
import java.util.UUID;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class OrderItemsService {
    private final OrderItemsRepository repository;

    public OrderItemsService(OrderItemsRepository repository) {
        this.repository = repository;
    }

    public OrderItemsResponse create(OrderItemsRequest request) {
        OrderItems entity = OrderItems.builder()
                .orderId(request.orderId())
        .itemId(request.itemId())
        .variantId(request.variantId())
        .itemNameSnapshot(request.itemNameSnapshot())
        .variantNameSnapshot(request.variantNameSnapshot())
        .quantity(request.quantity())
        .unitPrice(request.unitPrice())
        .totalPrice(request.totalPrice())
        .specialInstructions(request.specialInstructions())
                .build();
        return toResponse(repository.save(entity));
    }

    public OrderItemsResponse update(UUID id, OrderItemsRequest request) {
        OrderItems entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("OrderItems not found: " + id));
        entity.setOrderId(request.orderId());
entity.setItemId(request.itemId());
entity.setVariantId(request.variantId());
entity.setItemNameSnapshot(request.itemNameSnapshot());
entity.setVariantNameSnapshot(request.variantNameSnapshot());
entity.setQuantity(request.quantity());
entity.setUnitPrice(request.unitPrice());
entity.setTotalPrice(request.totalPrice());
entity.setSpecialInstructions(request.specialInstructions());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public OrderItemsResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("OrderItems not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<OrderItemsResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("OrderItems not found: " + id);
        }
        repository.deleteById(id);
    }

    private OrderItemsResponse toResponse(OrderItems entity) {
        return new OrderItemsResponse(
        entity.getOrderItemId(),
        entity.getOrderId(),
        entity.getItemId(),
        entity.getVariantId(),
        entity.getItemNameSnapshot(),
        entity.getVariantNameSnapshot(),
        entity.getQuantity(),
        entity.getUnitPrice(),
        entity.getTotalPrice(),
        entity.getSpecialInstructions()
        );
    }
}
