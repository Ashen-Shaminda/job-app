package com.ashen_dissanayake.reviewms.review.messaging;

import com.ashen_dissanayake.reviewms.review.domain.dtos.ReviewMessageDto;
import com.ashen_dissanayake.reviewms.review.domain.entities.Review;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class ReviewMessageProducer {
   private final RabbitTemplate rabbitTemplate;

   public ReviewMessageProducer(RabbitTemplate rabbitTemplate) {
      this.rabbitTemplate = rabbitTemplate;
   }

   public void sendReviewMessage(Review review) {
      ReviewMessageDto reviewMessageDto = new ReviewMessageDto();
      reviewMessageDto.setId(review.getId());
      reviewMessageDto.setTitle(review.getTitle());
      reviewMessageDto.setDescription(review.getDescription());
      reviewMessageDto.setRating(review.getRating());
      reviewMessageDto.setCompanyId(review.getCompanyId());
      rabbitTemplate.convertAndSend("company-rating-queue", reviewMessageDto);
   }
}
