package com.pomato.review.repository;

import java.util.UUID;
import com.pomato.review.entity.ReviewResponses;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ReviewResponsesRepository extends JpaRepository<ReviewResponses, UUID> {}
