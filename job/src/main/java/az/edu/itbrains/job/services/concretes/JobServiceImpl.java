package az.edu.itbrains.job.services.concretes;

import az.edu.itbrains.job.dtos.job.JobDetailsDto;
import az.edu.itbrains.job.dtos.job.JobDto;
import az.edu.itbrains.job.dtos.job.JobHomeDto;
import az.edu.itbrains.job.models.job.*;
import az.edu.itbrains.job.repositories.JobRepository;
import az.edu.itbrains.job.services.abstracts.JobService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

@Service
@RequiredArgsConstructor
public class JobServiceImpl implements JobService {
    private final JobRepository jobRepository;
    private final ModelMapper modelMapper;

    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM, yyyy", Locale.US);

    @Override
    public Job getJob(Long jobId) {
        return jobRepository.getReferenceById(jobId);
    }

    @Override
    public JobDetailsDto getJobDetails(Long jobId) {
        Job job=getJob(jobId);
        JobDetailsDto jobDetailsDto = modelMapper.map(job, JobDetailsDto.class);

        jobDetailsDto.publishedOn=job.getPublishedOn().format(formatter);

        jobDetailsDto.descriptions=job.getDescriptions()
                .stream().map(JobDescription::getDescription)
                .toList();
        jobDetailsDto.responsibilities=job.getResponsibilities()
                .stream().map(JobResponsibility::getResponsibility)
                .toList();
        jobDetailsDto.qualifications=job.getQualifications()
                 .stream().map(JobQualification::getQualification)
                 .toList();
        jobDetailsDto.benefits=job.getBenefits()
                .stream().map(JobBenefit::getBenefit)
                .toList();

        return jobDetailsDto;
    }

    @Override
    public List<JobDto> getJobDtos(String search, String category, String company, String location, String jobType) {
        search=search==null?"":search;
        location=location==null?"":location;
        jobType=jobType==null?"":jobType;
        category=category==null?"":category;
        company=company==null?"":company;

        String finalSearch = search.toLowerCase();
        String finalJobType = jobType;
        String finalLocation = location;
        String finalCategory = category;
        String finalCompany = company;
        return jobRepository.findAll()
                .stream()
                .filter(job->
                        job.getName().toLowerCase().contains(finalSearch) &&
                        job.getJobType().getName().startsWith(finalJobType) &&
                        job.getLocation().getName().startsWith(finalLocation) &&
                        job.getCategory().getName().startsWith(finalCategory) &&
                        job.getCompany().getName().startsWith(finalCompany)
                )
                .map(job-> {
                    JobDto jobDto=modelMapper.map(job, JobDto.class);
                    String deadline=job.getDeadLine().format(formatter);
                    jobDto.setDeadLine(deadline);
                    return jobDto;
                })
                .toList();
    }

    @Override
    public List<JobHomeDto> getHomeJobs() {
        return jobRepository.findAll()
                .stream()
                .map(job-> {
                    JobHomeDto jobHomeDto=modelMapper.map(job, JobHomeDto.class);
                    String deadline=job.getDeadLine().format(formatter);
                    jobHomeDto.setDeadLine(deadline);
                    return jobHomeDto;
                })
                .toList();
    }
}
