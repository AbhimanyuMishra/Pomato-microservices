package com.pomato.orderservice.repository;

import java.util.UUID;
import com.pomato.orderservice.entity.OrderItems;
import org.springframework.data.jpa.repository.JpaRepository;
public interface OrderItemsRepository extends JpaRepository<OrderItems, UUID> {}
