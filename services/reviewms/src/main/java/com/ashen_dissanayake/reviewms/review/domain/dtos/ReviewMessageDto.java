package com.ashen_dissanayake.reviewms.review.domain.dtos;

import lombok.Data;

@Data
public class ReviewMessageDto {
   private Long id;

   private String title;

   private String description;

   private double rating;

   private Long companyId;
}
