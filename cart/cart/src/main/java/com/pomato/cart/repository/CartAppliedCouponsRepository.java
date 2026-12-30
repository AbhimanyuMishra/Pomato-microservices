package com.pomato.cart.repository;

import java.util.UUID;
import com.pomato.cart.entity.CartAppliedCoupons;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CartAppliedCouponsRepository extends JpaRepository<CartAppliedCoupons, UUID> {}
