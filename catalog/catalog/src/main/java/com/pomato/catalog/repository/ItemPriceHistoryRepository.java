package com.pomato.catalog.repository;

import java.util.UUID;
import com.pomato.catalog.entity.ItemPriceHistory;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ItemPriceHistoryRepository extends JpaRepository<ItemPriceHistory, UUID> {}
