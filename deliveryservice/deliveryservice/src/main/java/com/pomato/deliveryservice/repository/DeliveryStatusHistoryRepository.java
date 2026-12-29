package com.pomato.deliveryservice.repository;
import com.pomato.deliveryservice.entity.DeliveryStatusHistory;
import org.springframework.data.jpa.repository.JpaRepository;
public interface DeliveryStatusHistoryRepository extends JpaRepository<DeliveryStatusHistory, UUID> {}
