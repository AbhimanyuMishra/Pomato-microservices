package com.pomato.orderservice.repository;

import java.util.UUID;
import com.pomato.orderservice.entity.Orders;
import org.springframework.data.jpa.repository.JpaRepository;
public interface OrdersRepository extends JpaRepository<Orders, UUID> {}
