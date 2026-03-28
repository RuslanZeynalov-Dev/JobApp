package az.edu.itbrains.job.models.job;

import az.edu.itbrains.job.models.Category;
import az.edu.itbrains.job.models.Company;
import az.edu.itbrains.job.models.JobType;
import az.edu.itbrains.job.models.Location;
import jakarta.persistence.*;
import lombok.Getter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name="jobs")
@Getter
public class Job {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    private String name;
    private Integer vacancyCount;
    private LocalDateTime deadLine;
    private Integer minSalary;
    private Integer maxSalary;

    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @ManyToOne
    @JoinColumn(name = "jobtype_id", nullable = false)
    private JobType jobType;

    @ManyToOne
    @JoinColumn(name="location_id", nullable = false)
    private Location location;

    @ManyToOne
    @JoinColumn(name="company_id", nullable = false)
    private Company company;

    @CreationTimestamp
    private LocalDateTime publishedOn;

    @OneToMany(mappedBy = "job")
    private List<JobDescription> descriptions;

    @OneToMany(mappedBy = "job")
    private List<JobResponsibility> responsibilities;

    @OneToMany(mappedBy = "job")
    private List<JobQualification> qualifications;

    @OneToMany(mappedBy = "job")
    private List<JobBenefit> benefits;
}
