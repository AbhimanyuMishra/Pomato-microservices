package com.pomato.deliveryservice.repository;

import java.util.UUID;
import com.pomato.deliveryservice.entity.DeliveryAssignments;
import org.springframework.data.jpa.repository.JpaRepository;
public interface DeliveryAssignmentsRepository extends JpaRepository<DeliveryAssignments, UUID> {}
