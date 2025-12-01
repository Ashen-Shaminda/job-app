package com.ashen_dissanayake.companyms.company.messaging;

import com.ashen_dissanayake.companyms.company.domain.dtos.ReviewMessageDto;
import com.ashen_dissanayake.companyms.company.services.CompanyService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class ReviewMessageConsumer {
   private final CompanyService companyService;

   public ReviewMessageConsumer(CompanyService companyService) {
      this.companyService = companyService;
   }

   @RabbitListener(queues = "company-rating-queue")
   public void consumeMessage(ReviewMessageDto reviewMessageDto) {
      companyService.updateACompanyRating(reviewMessageDto);
   }
}
