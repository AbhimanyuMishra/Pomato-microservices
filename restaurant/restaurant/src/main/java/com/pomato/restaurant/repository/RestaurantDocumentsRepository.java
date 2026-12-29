package com.pomato.restaurant.repository;
import com.pomato.restaurant.entity.RestaurantDocuments;
import org.springframework.data.jpa.repository.JpaRepository;
public interface RestaurantDocumentsRepository extends JpaRepository<RestaurantDocuments, UUID> {}
