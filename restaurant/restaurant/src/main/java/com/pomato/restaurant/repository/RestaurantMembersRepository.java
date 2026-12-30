package com.pomato.restaurant.repository;

import java.util.UUID;
import com.pomato.restaurant.entity.RestaurantMembers;
import org.springframework.data.jpa.repository.JpaRepository;
public interface RestaurantMembersRepository extends JpaRepository<RestaurantMembers, UUID> {}
