package az.edu.itbrains.job.dtos.candidate;

import az.edu.itbrains.job.dtos.job.JobHomeDto;
import az.edu.itbrains.job.models.job.Job;
import lombok.Getter;

@Getter
public class CandidateHomeDto {
    private String name;
    private String photoUrl;
    private JobHomeDto job;
}
