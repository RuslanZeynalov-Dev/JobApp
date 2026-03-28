package az.edu.itbrains.job.models.job;

import jakarta.persistence.*;
import lombok.Getter;

@Entity
@Getter
@Table(name="job_descriptions")
public class JobDescription {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String description;

    @ManyToOne
    @JoinColumn(name="job_id")
    private Job job;
}
