package az.edu.itbrains.job.models;

import az.edu.itbrains.job.models.job.Job;
import jakarta.persistence.*;
import lombok.Getter;

@Getter
@Entity
@Table(name="candidates")
public class Candidate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String photoUrl;

    @ManyToOne
    @JoinColumn(name="job_id",nullable = false)
    private Job job;
}
