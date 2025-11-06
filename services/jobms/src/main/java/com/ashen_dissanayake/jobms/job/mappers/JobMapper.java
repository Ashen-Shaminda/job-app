package com.ashen_dissanayake.jobms.job.mappers;

import com.ashen_dissanayake.jobms.job.domain.dtos.JobDto;
import com.ashen_dissanayake.jobms.job.domain.entities.Job;
import com.ashen_dissanayake.jobms.job.domain.entities.external.Company;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface JobMapper {
   @Mapping(target = "company", ignore = true)
   @Mapping(target = "review", ignore = true)
   JobDto toDto(Job job);
}
