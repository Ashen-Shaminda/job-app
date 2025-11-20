package com.ashen_dissanayake.jobms.job.services.impl;

import com.ashen_dissanayake.jobms.job.clients.CompanyClient;
import com.ashen_dissanayake.jobms.job.clients.ReviewClient;
import com.ashen_dissanayake.jobms.job.domain.dtos.JobDto;
import com.ashen_dissanayake.jobms.job.domain.entities.Job;
import com.ashen_dissanayake.jobms.job.domain.entities.external.Company;
import com.ashen_dissanayake.jobms.job.domain.entities.external.Review;
import com.ashen_dissanayake.jobms.job.mappers.JobMapper;
import com.ashen_dissanayake.jobms.job.repositories.JobRepository;
import com.ashen_dissanayake.jobms.job.services.JobService;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class JobServiceImpl implements JobService {
   private final JobRepository jobRepository;
   private final JobMapper jobMapper;
   private final CompanyClient companyClient;
   private final ReviewClient reviewClient;

   public JobServiceImpl(JobRepository jobRepository, JobMapper jobMapper, CompanyClient companyClient, ReviewClient reviewClient) {
      this.jobRepository = jobRepository;
      this.jobMapper = jobMapper;
      this.companyClient = companyClient;
      this.reviewClient = reviewClient;
   }

//   @CircuitBreaker(name = "jobServiceCircuitBreaker", fallbackMethod = "fallbackFindAllJobs")
//   @Retry(name = "jobServiceCircuitBreaker", fallbackMethod = "fallbackFindAllJobs")
   @RateLimiter(name="jobServiceRateLimiter", fallbackMethod = "fallbackFindAllJobs")
   @Override
   public List<JobDto> findAllJobs() {
      return jobRepository.findAll()
              .stream()
              .map(job -> {
                 Company company = companyClient.getCompany(job.getCompanyId());
                 List<Review> reviews = reviewClient.getReviews(job.getCompanyId());

                 JobDto jobDto = jobMapper.toDto(job);
                 jobDto.setCompany(company);
                 jobDto.setReview(reviews);

                 return jobDto;
              })
              .toList();
   }

   public List<JobDto> fallbackFindAllJobs(Throwable t) {
      List<Job> jobs = jobRepository.findAll();
      List<JobDto> jobDtos = new ArrayList<>();

      for (Job job : jobs) {
         JobDto jobDto = jobMapper.toDto(job);
         jobDtos.add(jobDto);
      }

      return jobDtos;
   }

   @Override
   public JobDto findJobById(Long id) {
      Job job = jobRepository.findById(id)
              .orElseThrow(() -> new RuntimeException("Job not found with id."));

      Company company = companyClient.getCompany(job.getCompanyId());
      List<Review> reviews = reviewClient.getReviews(job.getCompanyId());

      JobDto jobDto = jobMapper.toDto(job);
      jobDto.setCompany(company);
      jobDto.setReview(reviews);

      return jobDto;
   }

   @Override
   public void createJob(Job job) {
      jobRepository.save(job);
   }

   @Override
   public boolean updateJobById(Long id, Job updatedJob) {
      Optional<Job> updateJob = jobRepository.findById(id);

      if (updateJob.isPresent()) {
         Job job = updateJob.get();
         job.setTitle(updatedJob.getTitle());
         job.setDescription(updatedJob.getDescription());
         job.setMinSalary(updatedJob.getMinSalary());
         job.setMaxSalary(updatedJob.getMaxSalary());
         job.setLocation(updatedJob.getLocation());
         jobRepository.save(job);
         return true;
      }

      return false;
   }

   @Override
   public boolean deleteJobById(Long id) {
      try {
         jobRepository.deleteById(id);
         return true;
      } catch (Exception e) {
         return false;
      }
   }
}
