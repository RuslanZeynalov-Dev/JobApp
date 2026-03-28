package az.edu.itbrains.job.services.abstracts;

import az.edu.itbrains.job.dtos.JobTypeDto.JobTypeDto;

import java.util.List;

public interface JobTypeService {
    List<JobTypeDto> getJobTypes();
}
