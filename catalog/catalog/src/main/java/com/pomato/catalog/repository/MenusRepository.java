package com.pomato.catalog.repository;
import com.pomato.catalog.entity.Menus;
import org.springframework.data.jpa.repository.JpaRepository;
public interface MenusRepository extends JpaRepository<Menus, UUID> {}
