package com.pomato.orderservice.repository;

import java.util.UUID;
import com.pomato.orderservice.entity.OrderCancellations;
import org.springframework.data.jpa.repository.JpaRepository;
public interface OrderCancellationsRepository extends JpaRepository<OrderCancellations, UUID> {}
