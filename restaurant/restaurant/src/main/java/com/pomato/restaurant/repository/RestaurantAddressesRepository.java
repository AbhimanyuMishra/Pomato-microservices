package com.pomato.restaurant.repository;

import java.util.UUID;
import com.pomato.restaurant.entity.RestaurantAddresses;
import org.springframework.data.jpa.repository.JpaRepository;
public interface RestaurantAddressesRepository extends JpaRepository<RestaurantAddresses, UUID> {}
