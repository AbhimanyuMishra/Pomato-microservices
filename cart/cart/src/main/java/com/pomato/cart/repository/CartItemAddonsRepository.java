package com.pomato.cart.repository;
import com.pomato.cart.entity.CartItemAddons;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CartItemAddonsRepository extends JpaRepository<CartItemAddons, UUID> {}
