package com.pomato.restaurant.repository;

import java.util.UUID;
import com.pomato.restaurant.entity.RestaurantDocuments;
import org.springframework.data.jpa.repository.JpaRepository;
public interface RestaurantDocumentsRepository extends JpaRepository<RestaurantDocuments, UUID> {}
