package com.pomato.promotion.repository;

import java.util.UUID;
import com.pomato.promotion.entity.CouponRedemptions;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CouponRedemptionsRepository extends JpaRepository<CouponRedemptions, UUID> {}
