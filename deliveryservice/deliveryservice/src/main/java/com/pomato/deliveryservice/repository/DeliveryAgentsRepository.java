package com.pomato.deliveryservice.repository;

import java.util.UUID;
import com.pomato.deliveryservice.entity.DeliveryAgents;
import org.springframework.data.jpa.repository.JpaRepository;
public interface DeliveryAgentsRepository extends JpaRepository<DeliveryAgents, UUID> {}
