package com.pomato.catalog.repository;

import java.util.UUID;
import com.pomato.catalog.entity.ItemImages;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ItemImagesRepository extends JpaRepository<ItemImages, UUID> {}
