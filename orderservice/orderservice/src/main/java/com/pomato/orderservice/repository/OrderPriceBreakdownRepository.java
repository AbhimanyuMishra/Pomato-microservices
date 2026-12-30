package com.pomato.orderservice.repository;

import java.util.UUID;
import com.pomato.orderservice.entity.OrderPriceBreakdown;
import org.springframework.data.jpa.repository.JpaRepository;
public interface OrderPriceBreakdownRepository extends JpaRepository<OrderPriceBreakdown, UUID> {}
