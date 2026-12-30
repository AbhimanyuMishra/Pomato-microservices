package com.pomato.deliveryservice.repository;

import java.util.UUID;
import com.pomato.deliveryservice.entity.DeliveryAgentAvailability;
import org.springframework.data.jpa.repository.JpaRepository;
public interface DeliveryAgentAvailabilityRepository extends JpaRepository<DeliveryAgentAvailability, UUID> {}
