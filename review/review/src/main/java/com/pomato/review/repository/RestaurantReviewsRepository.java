package com.pomato.review.repository;

import java.util.UUID;
import com.pomato.review.entity.RestaurantReviews;
import org.springframework.data.jpa.repository.JpaRepository;
public interface RestaurantReviewsRepository extends JpaRepository<RestaurantReviews, UUID> {}
