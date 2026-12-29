package com.pomato.deliveryservice.repository;
import com.pomato.deliveryservice.entity.DeliveryAssignments;
import org.springframework.data.jpa.repository.JpaRepository;
public interface DeliveryAssignmentsRepository extends JpaRepository<DeliveryAssignments, UUID> {}
