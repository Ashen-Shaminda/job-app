package com.ashen_dissanayake.jobms.job.repositories;

import com.ashen_dissanayake.jobms.job.domain.entities.Job;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<Job, Long> {
}
