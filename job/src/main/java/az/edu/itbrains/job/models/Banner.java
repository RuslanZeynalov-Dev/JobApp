package az.edu.itbrains.job.models;

import jakarta.persistence.*;
import lombok.Getter;

@Entity
@Getter
@Table(name="banners")
public class Banner {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String banner;
    private String subBanner;

}