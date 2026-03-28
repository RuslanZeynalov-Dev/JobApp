package az.edu.itbrains.job.dtos.job;

import az.edu.itbrains.job.dtos.JobTypeDto.JobTypeDto;
import az.edu.itbrains.job.dtos.company.CompanyJobsDto;
import az.edu.itbrains.job.dtos.location.LocationHomeDto;
import az.edu.itbrains.job.dtos.location.LocationJobsDto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class JobDto {
    private Long id;
    private String name;
    private LocationJobsDto location;
    private JobTypeDto jobType;
    private String deadLine;
    private CompanyJobsDto company;

}