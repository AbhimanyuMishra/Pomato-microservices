package com.pomato.orderservice.repository;
import com.pomato.orderservice.entity.OrderStatusHistory;
import org.springframework.data.jpa.repository.JpaRepository;
public interface OrderStatusHistoryRepository extends JpaRepository<OrderStatusHistory, UUID> {}
