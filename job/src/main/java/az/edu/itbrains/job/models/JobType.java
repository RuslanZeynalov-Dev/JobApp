package az.edu.itbrains.job.models;

import jakarta.persistence.*;
import lombok.Getter;

@Entity
@Getter
@Table(name="jobtypes")
public class JobType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

}
