package com.ashen_dissanayake.reviewms.review.services;

import com.ashen_dissanayake.reviewms.review.domain.entities.Review;

import java.util.List;

public interface ReviewService {
   List<Review> getAllReviews(Long companyId);

   Review getAReviewById(Long reviewId);

   boolean createAReview(Long companyId, Review review);

   boolean updateAReview(Long reviewId, Review updatedReview);

   boolean deleteAReview(Long reviewId);
}
