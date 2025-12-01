package com.ashen_dissanayake.reviewms.review.controllers;

import com.ashen_dissanayake.reviewms.review.domain.entities.Review;
import com.ashen_dissanayake.reviewms.review.messaging.ReviewMessageProducer;
import com.ashen_dissanayake.reviewms.review.services.ReviewService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/reviews")
public class ReviewController {
   private final ReviewService reviewService;
   private final ReviewMessageProducer reviewMessageProducer;

   public ReviewController(ReviewService reviewService, ReviewMessageProducer reviewMessageProducer) {
      this.reviewService = reviewService;
      this.reviewMessageProducer = reviewMessageProducer;
   }

   @GetMapping
   public ResponseEntity<List<Review>> getAllReviews(@RequestParam Long companyId) {
      return new ResponseEntity<>(reviewService.getAllReviews(companyId), HttpStatus.OK);
   }

   @PostMapping
   public ResponseEntity<String> createAReview(@RequestParam Long companyId, @RequestBody Review review) {
      boolean createReview = reviewService.createAReview(companyId, review);

      if (createReview) {
         reviewMessageProducer.sendReviewMessage(review);
         return new ResponseEntity<>("Review created successfully.", HttpStatus.CREATED);
      } else
         return new ResponseEntity<>("Company not found.", HttpStatus.NOT_FOUND);
   }

   @GetMapping(path = "/{reviewId}")
   public ResponseEntity<Review> getAReview(@PathVariable Long reviewId) {
      Review review = reviewService.getAReviewById(reviewId);

      if (review != null)
         return new ResponseEntity<>(review, HttpStatus.OK);
      else
         return new ResponseEntity<>(HttpStatus.NOT_FOUND);
   }

   @PutMapping(path = "/{reviewId}")
   public ResponseEntity<String> updateAReview(@PathVariable Long reviewId, @RequestBody Review review) {
      boolean isReviewUpdated = reviewService.updateAReview(reviewId, review);

      if (isReviewUpdated)
         return new ResponseEntity<>("Review updated successfully.", HttpStatus.OK);
      else
         return new ResponseEntity<>("Company or Review not found.", HttpStatus.NOT_FOUND);
   }

   @DeleteMapping(path = "/{reviewId}")
   public ResponseEntity<String> deleteAReview(@PathVariable Long reviewId) {
      if (reviewService.deleteAReview(reviewId))
         return new ResponseEntity<>("Review deleted successfully.", HttpStatus.OK);
      else
         return new ResponseEntity<>("Review not found.", HttpStatus.NOT_FOUND);
   }

   @GetMapping(path = "/averageRating")
   public Double getAverageRating(@RequestParam Long companyId) {
      List<Review> reviewList = reviewService.getAllReviews(companyId);

      return reviewList.stream()
              .mapToDouble(Review::getRating)
              .average()
              .orElse(0.0);
   }
}
