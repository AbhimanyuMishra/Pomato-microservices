package com.pomato.promotion.repository;
import com.pomato.promotion.entity.Coupons;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CouponsRepository extends JpaRepository<Coupons, UUID> {}
