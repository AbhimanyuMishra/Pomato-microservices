package com.pomato.catalog.repository;

import java.util.UUID;
import com.pomato.catalog.entity.ItemAddons;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ItemAddonsRepository extends JpaRepository<ItemAddons, UUID> {}
