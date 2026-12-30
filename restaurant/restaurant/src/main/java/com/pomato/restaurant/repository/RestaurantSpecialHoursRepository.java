package com.pomato.restaurant.repository;

import java.util.UUID;
import com.pomato.restaurant.entity.RestaurantSpecialHours;
import org.springframework.data.jpa.repository.JpaRepository;
public interface RestaurantSpecialHoursRepository extends JpaRepository<RestaurantSpecialHours, UUID> {}
