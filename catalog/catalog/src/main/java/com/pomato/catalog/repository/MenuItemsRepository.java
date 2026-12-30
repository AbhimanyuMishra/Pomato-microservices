package com.pomato.catalog.repository;

import java.util.UUID;
import com.pomato.catalog.entity.MenuItems;
import org.springframework.data.jpa.repository.JpaRepository;
public interface MenuItemsRepository extends JpaRepository<MenuItems, UUID> {}
