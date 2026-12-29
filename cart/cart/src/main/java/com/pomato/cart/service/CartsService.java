package com.pomato.cart.service;

import com.pomato.cart.entity.Carts;
import com.pomato.cart.dto.request.CartsRequest;
import com.pomato.cart.dto.response.CartsResponse;
import com.pomato.cart.repository.CartsRepository;
import java.util.List;
import java.util.UUID;
import java.time.Instant;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CartsService {
    private final CartsRepository repository;

    public CartsService(CartsRepository repository) {
        this.repository = repository;
    }

    public CartsResponse create(CartsRequest request) {
        Carts entity = Carts.builder()
                .userId(request.userId())
        .restaurantId(request.restaurantId())
        .branchId(request.branchId())
        .cartStatus(request.cartStatus())
        .subtotalAmount(request.subtotalAmount())
        .currency(request.currency())
        .expiresAt(request.expiresAt())
                .build();
        return toResponse(repository.save(entity));
    }

    public CartsResponse update(UUID id, CartsRequest request) {
        Carts entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Carts not found: " + id));
        entity.setUserId(request.userId());
entity.setRestaurantId(request.restaurantId());
entity.setBranchId(request.branchId());
entity.setCartStatus(request.cartStatus());
entity.setSubtotalAmount(request.subtotalAmount());
entity.setCurrency(request.currency());
entity.setExpiresAt(request.expiresAt());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public CartsResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("Carts not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<CartsResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("Carts not found: " + id);
        }
        repository.deleteById(id);
    }

    private CartsResponse toResponse(Carts entity) {
        return new CartsResponse(
        entity.getCartId(),
        entity.getUserId(),
        entity.getRestaurantId(),
        entity.getBranchId(),
        entity.getCartStatus(),
        entity.getSubtotalAmount(),
        entity.getCurrency(),
        entity.getExpiresAt(),
        entity.getCreatedAt(),
        entity.getUpdatedAt(),
        entity.getVersion()
        );
    }
}
