package az.edu.itbrains.job.repositories;

import az.edu.itbrains.job.models.Banner;
import az.edu.itbrains.job.models.Location;
import az.edu.itbrains.job.models.Testimonial;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TestimonialRepository extends JpaRepository<Testimonial,Long> {

}

