package com.pomato.promotion.repository;

import java.util.UUID;
import com.pomato.promotion.entity.PromotionTargets;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PromotionTargetsRepository extends JpaRepository<PromotionTargets, UUID> {}
