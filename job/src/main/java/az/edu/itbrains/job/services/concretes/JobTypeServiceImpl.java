package az.edu.itbrains.job.services.concretes;

import az.edu.itbrains.job.dtos.JobTypeDto.JobTypeDto;
import az.edu.itbrains.job.repositories.JobTypeRepository;
import az.edu.itbrains.job.services.abstracts.JobTypeService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobTypeServiceImpl implements JobTypeService {
    private final JobTypeRepository jobTypeRepository;
    private final ModelMapper modelMapper;
    @Override
    public List<JobTypeDto> getJobTypes() {
        return jobTypeRepository.findAll()
                .stream()
                .map(jobType -> modelMapper.map(jobType, JobTypeDto.class))
                .toList();
    }
}
