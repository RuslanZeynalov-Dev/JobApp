package az.edu.itbrains.job.services.abstracts;

import java.util.List;

import az.edu.itbrains.job.dtos.testimonial.TestimonialHomeDto;


public interface TestimonialService {
    List<TestimonialHomeDto> getHomeTestimonials();
}
