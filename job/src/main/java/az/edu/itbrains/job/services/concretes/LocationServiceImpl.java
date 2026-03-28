package az.edu.itbrains.job.services.concretes;

import az.edu.itbrains.job.dtos.location.LocationJobsDto;
import org.modelmapper.ModelMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import az.edu.itbrains.job.dtos.location.LocationHomeDto;
import az.edu.itbrains.job.repositories.LocationRepository;
import az.edu.itbrains.job.services.abstracts.LocationService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LocationServiceImpl implements LocationService {
    private final LocationRepository locationRepository;
    private final ModelMapper modelMapper;
    @Override
    public List<LocationHomeDto> getHomeLocations() {
        return locationRepository.findAll()
                .stream().map(l->modelMapper.map(l, LocationHomeDto.class)).toList();
    }

    @Override
    public List<LocationJobsDto> getJobsLocations() {
        return locationRepository.findAll()
                .stream().map(l->modelMapper.map(l, LocationJobsDto.class)).toList();
    }
}
