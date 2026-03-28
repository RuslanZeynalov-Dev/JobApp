package az.edu.itbrains.job.models.job;

import jakarta.persistence.*;
import lombok.Getter;

@Entity
@Getter
@Table(name="job_responsibilities")
public class JobResponsibility {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String responsibility;

    @ManyToOne
    @JoinColumn(name="job_id")
    private Job job;
}