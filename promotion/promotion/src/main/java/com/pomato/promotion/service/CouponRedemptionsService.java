package com.pomato.promotion.service;

import com.pomato.promotion.entity.CouponRedemptions;
import com.pomato.promotion.dto.request.CouponRedemptionsRequest;
import com.pomato.promotion.dto.response.CouponRedemptionsResponse;
import com.pomato.promotion.repository.CouponRedemptionsRepository;
import java.util.List;
import java.util.UUID;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CouponRedemptionsService {
    private final CouponRedemptionsRepository repository;

    public CouponRedemptionsService(CouponRedemptionsRepository repository) {
        this.repository = repository;
    }

    public CouponRedemptionsResponse create(CouponRedemptionsRequest request) {
        CouponRedemptions entity = CouponRedemptions.builder()
                .couponId(request.couponId())
        .userId(request.userId())
        .orderId(request.orderId())
        .discountAmount(request.discountAmount())
        .redemptionStatus(request.redemptionStatus())
        .redeemedAt(request.redeemedAt())
                .build();
        return toResponse(repository.save(entity));
    }

    public CouponRedemptionsResponse update(UUID id, CouponRedemptionsRequest request) {
        CouponRedemptions entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("CouponRedemptions not found: " + id));
        entity.setCouponId(request.couponId());
entity.setUserId(request.userId());
entity.setOrderId(request.orderId());
entity.setDiscountAmount(request.discountAmount());
entity.setRedemptionStatus(request.redemptionStatus());
entity.setRedeemedAt(request.redeemedAt());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public CouponRedemptionsResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("CouponRedemptions not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<CouponRedemptionsResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("CouponRedemptions not found: " + id);
        }
        repository.deleteById(id);
    }

    private CouponRedemptionsResponse toResponse(CouponRedemptions entity) {
        return new CouponRedemptionsResponse(
        entity.getRedemptionId(),
        entity.getCouponId(),
        entity.getUserId(),
        entity.getOrderId(),
        entity.getDiscountAmount(),
        entity.getRedemptionStatus(),
        entity.getRedeemedAt()
        );
    }
}
