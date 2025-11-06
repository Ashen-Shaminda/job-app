package com.ashen_dissanayake.jobms.job.controllers;

import com.ashen_dissanayake.jobms.job.domain.dtos.JobDto;
import com.ashen_dissanayake.jobms.job.domain.entities.Job;
import com.ashen_dissanayake.jobms.job.services.JobService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/jobs")
public class JobController {
   private JobService jobService;

   public JobController(JobService jobService) {
      this.jobService = jobService;
   }

   @GetMapping
   public ResponseEntity<List<JobDto>> findAll() {
      List<JobDto> jobs = jobService.findAllJobs();

      return new ResponseEntity<>(jobs, HttpStatus.OK);
   }

   @PostMapping
   public ResponseEntity<String> createAJob(@RequestBody Job job) {
      jobService.createJob(job);

      return new ResponseEntity<>("request passed successfully.", HttpStatus.CREATED);
   }

   @GetMapping(path = "/{id}")
   public ResponseEntity<JobDto> getJobById(@PathVariable Long id) {
      JobDto findJob = jobService.findJobById(id);

      if (findJob != null)
         return new ResponseEntity<JobDto>(findJob, HttpStatus.OK);

      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
   }

   @DeleteMapping(path = "/{id}")
   public ResponseEntity<String> deleteJob(@PathVariable Long id) {
      boolean delete = jobService.deleteJobById(id);

      if (delete) return new ResponseEntity<>("job deleted successfully.", HttpStatus.OK);

      return new ResponseEntity<>("", HttpStatus.NOT_FOUND);
   }

   @PutMapping(path = "/{id}")
   public ResponseEntity<String> updateJob(@PathVariable Long id, @RequestBody Job updatedJob) {
      boolean updated = jobService.updateJobById(id, updatedJob);

      if (updated) return new ResponseEntity<>("job updated successfully.", HttpStatus.OK);

      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
   }
}
