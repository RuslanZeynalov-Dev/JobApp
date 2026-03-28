package az.edu.itbrains.job.services.abstracts;

import az.edu.itbrains.job.dtos.job.JobDetailsDto;
import az.edu.itbrains.job.dtos.job.JobDto;
import az.edu.itbrains.job.dtos.job.JobHomeDto;
import az.edu.itbrains.job.models.job.Job;

import java.util.List;

public interface JobService {
    List<JobHomeDto> getHomeJobs();
    Job getJob(Long jobId);
    JobDetailsDto getJobDetails(Long jobId);

    List<JobDto> getJobDtos(String search, String category, String company, String location, String jobType);
}
