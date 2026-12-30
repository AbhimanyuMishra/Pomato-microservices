package com.pomato.restaurant.repository;

import java.util.UUID;
import com.pomato.restaurant.entity.RestaurantBranches;
import org.springframework.data.jpa.repository.JpaRepository;
public interface RestaurantBranchesRepository extends JpaRepository<RestaurantBranches, UUID> {}
