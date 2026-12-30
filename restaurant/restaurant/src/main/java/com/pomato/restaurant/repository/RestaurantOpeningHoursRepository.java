package com.pomato.restaurant.repository;

import java.util.UUID;
import com.pomato.restaurant.entity.RestaurantOpeningHours;
import org.springframework.data.jpa.repository.JpaRepository;
public interface RestaurantOpeningHoursRepository extends JpaRepository<RestaurantOpeningHours, UUID> {}
