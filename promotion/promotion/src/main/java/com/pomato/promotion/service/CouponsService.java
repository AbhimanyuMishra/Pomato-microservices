package com.pomato.promotion.service;

import com.pomato.promotion.entity.Coupons;
import com.pomato.promotion.dto.request.CouponsRequest;
import com.pomato.promotion.dto.response.CouponsResponse;
import com.pomato.promotion.repository.CouponsRepository;
import java.util.List;
import java.util.UUID;
import java.time.Instant;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CouponsService {
    private final CouponsRepository repository;

    public CouponsService(CouponsRepository repository) {
        this.repository = repository;
    }

    public CouponsResponse create(CouponsRequest request) {
        Coupons entity = Coupons.builder()
                .couponCode(request.couponCode())
        .couponName(request.couponName())
        .description(request.description())
        .discountType(request.discountType())
        .discountValue(request.discountValue())
        .maximumDiscount(request.maximumDiscount())
        .minimumOrderAmount(request.minimumOrderAmount())
        .usageLimit(request.usageLimit())
        .perUserLimit(request.perUserLimit())
        .validFrom(request.validFrom())
        .validUntil(request.validUntil())
        .couponStatus(request.couponStatus())
                .build();
        return toResponse(repository.save(entity));
    }

    public CouponsResponse update(UUID id, CouponsRequest request) {
        Coupons entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Coupons not found: " + id));
        entity.setCouponCode(request.couponCode());
entity.setCouponName(request.couponName());
entity.setDescription(request.description());
entity.setDiscountType(request.discountType());
entity.setDiscountValue(request.discountValue());
entity.setMaximumDiscount(request.maximumDiscount());
entity.setMinimumOrderAmount(request.minimumOrderAmount());
entity.setUsageLimit(request.usageLimit());
entity.setPerUserLimit(request.perUserLimit());
entity.setValidFrom(request.validFrom());
entity.setValidUntil(request.validUntil());
entity.setCouponStatus(request.couponStatus());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public CouponsResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("Coupons not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<CouponsResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("Coupons not found: " + id);
        }
        repository.deleteById(id);
    }

    private CouponsResponse toResponse(Coupons entity) {
        return new CouponsResponse(
        entity.getCouponId(),
        entity.getCouponCode(),
        entity.getCouponName(),
        entity.getDescription(),
        entity.getDiscountType(),
        entity.getDiscountValue(),
        entity.getMaximumDiscount(),
        entity.getMinimumOrderAmount(),
        entity.getUsageLimit(),
        entity.getPerUserLimit(),
        entity.getValidFrom(),
        entity.getValidUntil(),
        entity.getCouponStatus(),
        entity.getCreatedAt(),
        entity.getUpdatedAt()
        );
    }
}
