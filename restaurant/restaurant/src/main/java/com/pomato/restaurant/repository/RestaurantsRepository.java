package com.pomato.restaurant.repository;

import java.util.UUID;
import com.pomato.restaurant.entity.Restaurants;
import org.springframework.data.jpa.repository.JpaRepository;
public interface RestaurantsRepository extends JpaRepository<Restaurants, UUID> {}
