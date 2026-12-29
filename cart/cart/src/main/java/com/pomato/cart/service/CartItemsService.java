package com.pomato.cart.service;

import com.pomato.cart.entity.CartItems;
import com.pomato.cart.dto.request.CartItemsRequest;
import com.pomato.cart.dto.response.CartItemsResponse;
import com.pomato.cart.repository.CartItemsRepository;
import java.util.List;
import java.util.UUID;
import java.time.Instant;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CartItemsService {
    private final CartItemsRepository repository;

    public CartItemsService(CartItemsRepository repository) {
        this.repository = repository;
    }

    public CartItemsResponse create(CartItemsRequest request) {
        CartItems entity = CartItems.builder()
                .cartId(request.cartId())
        .itemId(request.itemId())
        .variantId(request.variantId())
        .itemNameSnapshot(request.itemNameSnapshot())
        .quantity(request.quantity())
        .unitPriceSnapshot(request.unitPriceSnapshot())
        .totalPrice(request.totalPrice())
        .specialInstructions(request.specialInstructions())
                .build();
        return toResponse(repository.save(entity));
    }

    public CartItemsResponse update(UUID id, CartItemsRequest request) {
        CartItems entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("CartItems not found: " + id));
        entity.setCartId(request.cartId());
entity.setItemId(request.itemId());
entity.setVariantId(request.variantId());
entity.setItemNameSnapshot(request.itemNameSnapshot());
entity.setQuantity(request.quantity());
entity.setUnitPriceSnapshot(request.unitPriceSnapshot());
entity.setTotalPrice(request.totalPrice());
entity.setSpecialInstructions(request.specialInstructions());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public CartItemsResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("CartItems not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<CartItemsResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("CartItems not found: " + id);
        }
        repository.deleteById(id);
    }

    private CartItemsResponse toResponse(CartItems entity) {
        return new CartItemsResponse(
        entity.getCartItemId(),
        entity.getCartId(),
        entity.getItemId(),
        entity.getVariantId(),
        entity.getItemNameSnapshot(),
        entity.getQuantity(),
        entity.getUnitPriceSnapshot(),
        entity.getTotalPrice(),
        entity.getSpecialInstructions(),
        entity.getCreatedAt(),
        entity.getUpdatedAt()
        );
    }
}
