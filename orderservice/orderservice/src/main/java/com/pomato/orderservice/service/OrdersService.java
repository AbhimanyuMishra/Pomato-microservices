package com.pomato.orderservice.service;

import com.pomato.orderservice.entity.Orders;
import com.pomato.orderservice.dto.request.OrdersRequest;
import com.pomato.orderservice.dto.response.OrdersResponse;
import com.pomato.orderservice.repository.OrdersRepository;
import java.util.List;
import java.util.UUID;
import java.time.Instant;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class OrdersService {
    private final OrdersRepository repository;

    public OrdersService(OrdersRepository repository) {
        this.repository = repository;
    }

    public OrdersResponse create(OrdersRequest request) {
        Orders entity = Orders.builder()
                .orderNumber(request.orderNumber())
        .userId(request.userId())
        .restaurantId(request.restaurantId())
        .branchId(request.branchId())
        .addressId(request.addressId())
        .orderType(request.orderType())
        .orderStatus(request.orderStatus())
        .subtotalAmount(request.subtotalAmount())
        .discountAmount(request.discountAmount())
        .taxAmount(request.taxAmount())
        .deliveryFee(request.deliveryFee())
        .packagingFee(request.packagingFee())
        .platformFee(request.platformFee())
        .totalAmount(request.totalAmount())
        .currency(request.currency())
        .specialInstructions(request.specialInstructions())
        .estimatedDeliveryAt(request.estimatedDeliveryAt())
        .placedAt(request.placedAt())
        .confirmedAt(request.confirmedAt())
        .deliveredAt(request.deliveredAt())
        .cancelledAt(request.cancelledAt())
                .build();
        return toResponse(repository.save(entity));
    }

    public OrdersResponse update(UUID id, OrdersRequest request) {
        Orders entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Orders not found: " + id));
        entity.setOrderNumber(request.orderNumber());
entity.setUserId(request.userId());
entity.setRestaurantId(request.restaurantId());
entity.setBranchId(request.branchId());
entity.setAddressId(request.addressId());
entity.setOrderType(request.orderType());
entity.setOrderStatus(request.orderStatus());
entity.setSubtotalAmount(request.subtotalAmount());
entity.setDiscountAmount(request.discountAmount());
entity.setTaxAmount(request.taxAmount());
entity.setDeliveryFee(request.deliveryFee());
entity.setPackagingFee(request.packagingFee());
entity.setPlatformFee(request.platformFee());
entity.setTotalAmount(request.totalAmount());
entity.setCurrency(request.currency());
entity.setSpecialInstructions(request.specialInstructions());
entity.setEstimatedDeliveryAt(request.estimatedDeliveryAt());
entity.setPlacedAt(request.placedAt());
entity.setConfirmedAt(request.confirmedAt());
entity.setDeliveredAt(request.deliveredAt());
entity.setCancelledAt(request.cancelledAt());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public OrdersResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("Orders not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<OrdersResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("Orders not found: " + id);
        }
        repository.deleteById(id);
    }

    private OrdersResponse toResponse(Orders entity) {
        return new OrdersResponse(
        entity.getOrderId(),
        entity.getOrderNumber(),
        entity.getUserId(),
        entity.getRestaurantId(),
        entity.getBranchId(),
        entity.getAddressId(),
        entity.getOrderType(),
        entity.getOrderStatus(),
        entity.getSubtotalAmount(),
        entity.getDiscountAmount(),
        entity.getTaxAmount(),
        entity.getDeliveryFee(),
        entity.getPackagingFee(),
        entity.getPlatformFee(),
        entity.getTotalAmount(),
        entity.getCurrency(),
        entity.getSpecialInstructions(),
        entity.getEstimatedDeliveryAt(),
        entity.getPlacedAt(),
        entity.getConfirmedAt(),
        entity.getDeliveredAt(),
        entity.getCancelledAt(),
        entity.getCreatedAt(),
        entity.getUpdatedAt(),
        entity.getVersion()
        );
    }
}
