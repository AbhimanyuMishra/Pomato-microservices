package com.pomato.orderservice.repository;

import java.util.UUID;
import com.pomato.orderservice.entity.OrderIdempotency;
import org.springframework.data.jpa.repository.JpaRepository;
public interface OrderIdempotencyRepository extends JpaRepository<OrderIdempotency, UUID> {}
