package com.pomato.review.repository;
import com.pomato.review.entity.ReviewResponses;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ReviewResponsesRepository extends JpaRepository<ReviewResponses, UUID> {}
