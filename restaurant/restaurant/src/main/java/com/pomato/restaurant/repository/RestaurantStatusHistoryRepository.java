package com.pomato.restaurant.repository;

import java.util.UUID;
import com.pomato.restaurant.entity.RestaurantStatusHistory;
import org.springframework.data.jpa.repository.JpaRepository;
public interface RestaurantStatusHistoryRepository extends JpaRepository<RestaurantStatusHistory, UUID> {}
