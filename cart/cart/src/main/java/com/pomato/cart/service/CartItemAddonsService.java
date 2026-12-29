package com.pomato.cart.service;

import com.pomato.cart.entity.CartItemAddons;
import com.pomato.cart.dto.request.CartItemAddonsRequest;
import com.pomato.cart.dto.response.CartItemAddonsResponse;
import com.pomato.cart.repository.CartItemAddonsRepository;
import java.util.List;
import java.util.UUID;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CartItemAddonsService {
    private final CartItemAddonsRepository repository;

    public CartItemAddonsService(CartItemAddonsRepository repository) {
        this.repository = repository;
    }

    public CartItemAddonsResponse create(CartItemAddonsRequest request) {
        CartItemAddons entity = CartItemAddons.builder()
                .cartItemId(request.cartItemId())
        .addonId(request.addonId())
        .addonNameSnapshot(request.addonNameSnapshot())
        .quantity(request.quantity())
        .priceSnapshot(request.priceSnapshot())
                .build();
        return toResponse(repository.save(entity));
    }

    public CartItemAddonsResponse update(UUID id, CartItemAddonsRequest request) {
        CartItemAddons entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("CartItemAddons not found: " + id));
        entity.setCartItemId(request.cartItemId());
entity.setAddonId(request.addonId());
entity.setAddonNameSnapshot(request.addonNameSnapshot());
entity.setQuantity(request.quantity());
entity.setPriceSnapshot(request.priceSnapshot());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public CartItemAddonsResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("CartItemAddons not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<CartItemAddonsResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("CartItemAddons not found: " + id);
        }
        repository.deleteById(id);
    }

    private CartItemAddonsResponse toResponse(CartItemAddons entity) {
        return new CartItemAddonsResponse(
        entity.getCartItemAddonId(),
        entity.getCartItemId(),
        entity.getAddonId(),
        entity.getAddonNameSnapshot(),
        entity.getQuantity(),
        entity.getPriceSnapshot()
        );
    }
}
