package com.pomato.orderservice.repository;

import java.util.UUID;
import com.pomato.orderservice.entity.OrderItemAddons;
import org.springframework.data.jpa.repository.JpaRepository;
public interface OrderItemAddonsRepository extends JpaRepository<OrderItemAddons, UUID> {}
