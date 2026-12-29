package com.pomato.cart.service;

import com.pomato.cart.entity.CartAppliedCoupons;
import com.pomato.cart.dto.request.CartAppliedCouponsRequest;
import com.pomato.cart.dto.response.CartAppliedCouponsResponse;
import com.pomato.cart.repository.CartAppliedCouponsRepository;
import java.util.List;
import java.util.UUID;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CartAppliedCouponsService {
    private final CartAppliedCouponsRepository repository;

    public CartAppliedCouponsService(CartAppliedCouponsRepository repository) {
        this.repository = repository;
    }

    public CartAppliedCouponsResponse create(CartAppliedCouponsRequest request) {
        CartAppliedCoupons entity = CartAppliedCoupons.builder()
                .cartId(request.cartId())
        .couponId(request.couponId())
        .discountAmount(request.discountAmount())
        .appliedAt(request.appliedAt())
                .build();
        return toResponse(repository.save(entity));
    }

    public CartAppliedCouponsResponse update(UUID id, CartAppliedCouponsRequest request) {
        CartAppliedCoupons entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("CartAppliedCoupons not found: " + id));
        entity.setCartId(request.cartId());
entity.setCouponId(request.couponId());
entity.setDiscountAmount(request.discountAmount());
entity.setAppliedAt(request.appliedAt());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public CartAppliedCouponsResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("CartAppliedCoupons not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<CartAppliedCouponsResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("CartAppliedCoupons not found: " + id);
        }
        repository.deleteById(id);
    }

    private CartAppliedCouponsResponse toResponse(CartAppliedCoupons entity) {
        return new CartAppliedCouponsResponse(
        entity.getCartCouponId(),
        entity.getCartId(),
        entity.getCouponId(),
        entity.getDiscountAmount(),
        entity.getAppliedAt()
        );
    }
}
