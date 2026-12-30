package com.pomato.deliveryservice.repository;

import java.util.UUID;
import com.pomato.deliveryservice.entity.DeliveryLocations;
import org.springframework.data.jpa.repository.JpaRepository;
public interface DeliveryLocationsRepository extends JpaRepository<DeliveryLocations, UUID> {}
