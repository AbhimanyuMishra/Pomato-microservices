package com.pomato.catalog.repository;

import java.util.UUID;
import com.pomato.catalog.entity.ItemAvailability;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ItemAvailabilityRepository extends JpaRepository<ItemAvailability, UUID> {}
