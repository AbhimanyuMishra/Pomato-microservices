package com.pomato.review.repository;

import java.util.UUID;
import com.pomato.review.entity.ReviewImages;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ReviewImagesRepository extends JpaRepository<ReviewImages, UUID> {}
