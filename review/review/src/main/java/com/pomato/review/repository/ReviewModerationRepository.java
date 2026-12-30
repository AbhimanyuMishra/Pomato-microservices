package com.pomato.review.repository;

import java.util.UUID;
import com.pomato.review.entity.ReviewModeration;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ReviewModerationRepository extends JpaRepository<ReviewModeration, UUID> {}
