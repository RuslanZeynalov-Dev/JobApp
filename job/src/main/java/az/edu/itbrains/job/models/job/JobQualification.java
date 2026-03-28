package az.edu.itbrains.job.models.job;

import jakarta.persistence.*;
import lombok.Getter;

@Entity
@Getter
@Table(name="job_qualifications")
public class JobQualification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String qualification;

    @ManyToOne
    @JoinColumn(name="job_id")
    private Job job;
}