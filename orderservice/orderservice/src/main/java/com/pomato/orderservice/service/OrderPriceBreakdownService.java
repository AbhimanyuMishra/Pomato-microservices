package com.pomato.orderservice.service;

import com.pomato.orderservice.entity.OrderPriceBreakdown;
import com.pomato.orderservice.dto.request.OrderPriceBreakdownRequest;
import com.pomato.orderservice.dto.response.OrderPriceBreakdownResponse;
import com.pomato.orderservice.repository.OrderPriceBreakdownRepository;
import java.util.List;
import java.util.UUID;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class OrderPriceBreakdownService {
    private final OrderPriceBreakdownRepository repository;

    public OrderPriceBreakdownService(OrderPriceBreakdownRepository repository) {
        this.repository = repository;
    }

    public OrderPriceBreakdownResponse create(OrderPriceBreakdownRequest request) {
        OrderPriceBreakdown entity = OrderPriceBreakdown.builder()
                .orderId(request.orderId())
        .chargeType(request.chargeType())
        .description(request.description())
        .amount(request.amount())
        .currency(request.currency())
                .build();
        return toResponse(repository.save(entity));
    }

    public OrderPriceBreakdownResponse update(UUID id, OrderPriceBreakdownRequest request) {
        OrderPriceBreakdown entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("OrderPriceBreakdown not found: " + id));
        entity.setOrderId(request.orderId());
entity.setChargeType(request.chargeType());
entity.setDescription(request.description());
entity.setAmount(request.amount());
entity.setCurrency(request.currency());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public OrderPriceBreakdownResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("OrderPriceBreakdown not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<OrderPriceBreakdownResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("OrderPriceBreakdown not found: " + id);
        }
        repository.deleteById(id);
    }

    private OrderPriceBreakdownResponse toResponse(OrderPriceBreakdown entity) {
        return new OrderPriceBreakdownResponse(
        entity.getBreakdownId(),
        entity.getOrderId(),
        entity.getChargeType(),
        entity.getDescription(),
        entity.getAmount(),
        entity.getCurrency()
        );
    }
}
