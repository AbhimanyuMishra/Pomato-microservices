package com.pomato.restaurant.repository;
import com.pomato.restaurant.entity.RestaurantSpecialHours;
import org.springframework.data.jpa.repository.JpaRepository;
public interface RestaurantSpecialHoursRepository extends JpaRepository<RestaurantSpecialHours, UUID> {}
