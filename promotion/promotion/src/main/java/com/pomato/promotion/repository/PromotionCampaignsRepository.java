package com.pomato.promotion.repository;

import java.util.UUID;
import com.pomato.promotion.entity.PromotionCampaigns;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PromotionCampaignsRepository extends JpaRepository<PromotionCampaigns, UUID> {}
