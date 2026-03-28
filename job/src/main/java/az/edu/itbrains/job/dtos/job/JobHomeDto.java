package az.edu.itbrains.job.dtos.job;

import az.edu.itbrains.job.dtos.JobTypeDto.JobTypeHomeDto;
import az.edu.itbrains.job.dtos.location.LocationHomeDto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class JobHomeDto {
    private Long id;
    private String name;
    private LocationHomeDto location;
    private JobTypeHomeDto jobType;
    private String deadLine;
}
