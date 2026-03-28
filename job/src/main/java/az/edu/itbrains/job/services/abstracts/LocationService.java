package az.edu.itbrains.job.services.abstracts;

import az.edu.itbrains.job.dtos.location.LocationHomeDto;
import az.edu.itbrains.job.dtos.location.LocationJobsDto;
import az.edu.itbrains.job.models.Banner;
import az.edu.itbrains.job.models.Location;

import java.util.List;

public interface LocationService {
    List<LocationHomeDto> getHomeLocations();

    List<LocationJobsDto> getJobsLocations();
}
