package com.pomato.review.repository;

import java.util.UUID;
import com.pomato.review.entity.DeliveryReviews;
import org.springframework.data.jpa.repository.JpaRepository;
public interface DeliveryReviewsRepository extends JpaRepository<DeliveryReviews, UUID> {}
