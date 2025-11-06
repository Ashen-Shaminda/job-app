package com.ashen_dissanayake.jobms.job.domain.dtos;

import com.ashen_dissanayake.jobms.job.domain.entities.external.Company;
import com.ashen_dissanayake.jobms.job.domain.entities.external.Review;
import lombok.Data;

import java.util.List;

@Data
public class JobDto {
   private Long id;

   private String title;

   private String description;

   private String minSalary;

   private String maxSalary;

   private String location;

   private Company company;

   private List<Review> review;
}
