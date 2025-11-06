package com.ashen_dissanayake.jobms.job.domain.entities.external;

import lombok.Data;

@Data
public class Review {
   private Long id;

   private String title;

   private String description;

   private double rating;
}
