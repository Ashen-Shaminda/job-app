package com.ashen_dissanayake.reviewms.review.services.impl;


import com.ashen_dissanayake.reviewms.review.domain.entities.Review;
import com.ashen_dissanayake.reviewms.review.repositories.ReviewRepository;
import com.ashen_dissanayake.reviewms.review.services.ReviewService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewServiceImpl implements ReviewService {
   private ReviewRepository reviewRepository;

   public ReviewServiceImpl(ReviewRepository reviewRepository) {
      this.reviewRepository = reviewRepository;
   }


   @Override
   public List<Review> getAllReviews(Long companyId) {
      return reviewRepository.findByCompanyId(companyId);
   }

   @Override
   public Review getAReviewById(Long reviewId) {
      return reviewRepository.findById(reviewId).orElse(null);
   }

   @Override
   public boolean createAReview(Long companyId, Review review) {
      if (companyId != null && review != null) {
         review.setCompanyId(companyId);
         reviewRepository.save(review);

         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean updateAReview(Long reviewId, Review updatedReview) {
      Review review = reviewRepository.findById(reviewId).orElse(null);

      if (review != null) {
         review.setTitle(updatedReview.getTitle());
         review.setDescription(updatedReview.getDescription());
         review.setRating(updatedReview.getRating());
         review.setCompanyId(updatedReview.getCompanyId());
         reviewRepository.save(updatedReview);

         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean deleteAReview(Long reviewId) {
      Review review = reviewRepository.findById(reviewId).orElse(null);

      if (review != null) {
         reviewRepository.delete(review);

         return true;
      } else {
         return false;
      }
   }
}
