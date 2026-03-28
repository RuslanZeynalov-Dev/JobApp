package az.edu.itbrains.job.models.job;

import jakarta.persistence.*;
import lombok.Getter;

@Entity
@Getter
@Table(name="job_benefits")
public class JobBenefit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String benefit;

    @ManyToOne
    @JoinColumn(name="job_id")
    private Job job;
}
