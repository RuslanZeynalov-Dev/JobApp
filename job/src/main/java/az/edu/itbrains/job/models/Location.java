package az.edu.itbrains.job.models;

import jakarta.persistence.*;
import lombok.Getter;

@Getter
@Entity
@Table(name="locations")
public class Location {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
}
