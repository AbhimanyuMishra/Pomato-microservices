package com.pomato.catalog.repository;

import java.util.UUID;
import com.pomato.catalog.entity.ItemVariants;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ItemVariantsRepository extends JpaRepository<ItemVariants, UUID> {}
