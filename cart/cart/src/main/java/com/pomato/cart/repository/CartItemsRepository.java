package com.pomato.cart.repository;

import java.util.UUID;
import com.pomato.cart.entity.CartItems;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CartItemsRepository extends JpaRepository<CartItems, UUID> {}
