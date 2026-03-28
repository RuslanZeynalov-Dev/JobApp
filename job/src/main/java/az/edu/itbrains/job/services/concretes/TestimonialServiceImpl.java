package az.edu.itbrains.job.services.concretes;

import java.util.List;

import az.edu.itbrains.job.dtos.testimonial.TestimonialHomeDto;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import az.edu.itbrains.job.models.Testimonial;
import az.edu.itbrains.job.repositories.TestimonialRepository;
import az.edu.itbrains.job.services.abstracts.TestimonialService;


@Service
@RequiredArgsConstructor
public class TestimonialServiceImpl implements TestimonialService {
    private final TestimonialRepository testimonialRepository;
    private final ModelMapper modelMapper;
    public List<TestimonialHomeDto> getHomeTestimonials() {
        return testimonialRepository.findAll()
                .stream()
                .map(t->modelMapper.map(t, TestimonialHomeDto.class))
                .toList();
    }
}
