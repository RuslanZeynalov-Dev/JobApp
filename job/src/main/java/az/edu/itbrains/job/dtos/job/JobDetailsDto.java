package az.edu.itbrains.job.dtos.job;

import az.edu.itbrains.job.models.Category;
import az.edu.itbrains.job.models.Company;
import az.edu.itbrains.job.models.JobType;
import az.edu.itbrains.job.models.Location;
import az.edu.itbrains.job.models.job.JobBenefit;
import az.edu.itbrains.job.models.job.JobDescription;
import az.edu.itbrains.job.models.job.JobQualification;
import az.edu.itbrains.job.models.job.JobResponsibility;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.List;

public class JobDetailsDto {
    public Long id;
    public String name;
    public Integer vacancyCount;
    public Integer minSalary;
    public Integer maxSalary;
    public Category category;
    public JobType jobType;
    public Location location;
    public Company company;

    public String publishedOn;
    public String deadLine;
    public List<String> descriptions;
    public List<String> responsibilities;
    public List<String> qualifications;
    public List<String> benefits;
}
