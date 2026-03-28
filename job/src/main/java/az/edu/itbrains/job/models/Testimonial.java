package az.edu.itbrains.job.models;

import jakarta.persistence.*;
import lombok.Getter;

@Entity
@Getter
@Table(name="testimonials")
public class Testimonial {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    public String photoUrl;

    public String testimonial;

    public String teller;
}
