package com.ashen_dissanayake.reviewms.review.repositories;

import com.ashen_dissanayake.reviewms.review.domain.entities.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {
   List<Review> findByCompanyId(Long companyId);
}
