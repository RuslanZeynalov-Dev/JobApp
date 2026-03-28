package az.edu.itbrains.job.models;

import jakarta.persistence.*;
import lombok.Getter;

@Getter
@Entity
@Table(name="companies")
public class Company {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
}
