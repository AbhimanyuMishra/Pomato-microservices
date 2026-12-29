package com.pomato.cart.repository;
import com.pomato.cart.entity.Carts;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CartsRepository extends JpaRepository<Carts, UUID> {}
