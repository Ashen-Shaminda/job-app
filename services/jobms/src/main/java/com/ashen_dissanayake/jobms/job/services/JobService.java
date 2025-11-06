package com.ashen_dissanayake.jobms.job.services;

import com.ashen_dissanayake.jobms.job.domain.dtos.JobDto;
import com.ashen_dissanayake.jobms.job.domain.entities.Job;

import java.util.List;

public interface JobService {
   List<JobDto> findAllJobs();

   void createJob(Job job);

   JobDto findJobById(Long id);

   boolean deleteJobById(Long id);

   boolean updateJobById(Long id, Job updatedJob);

}
