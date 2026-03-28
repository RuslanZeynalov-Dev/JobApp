package az.edu.itbrains.job.services.concretes;

import az.edu.itbrains.job.dtos.category.CategoryHomeDto;
import az.edu.itbrains.job.dtos.category.CategoryJobsDto;
import az.edu.itbrains.job.models.Category;
import az.edu.itbrains.job.repositories.CategoryRepository;
import az.edu.itbrains.job.services.abstracts.CategoryService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;
    private final ModelMapper modelMapper;
    public int getVacancyCount(Category category) {
        return categoryRepository.getVacancyCount(category.getId());
    }
    public List<CategoryHomeDto> getHomeCategories(){
        return categoryRepository.findAll()
                .stream()
                .map(category-> new CategoryHomeDto(category.getId(), category.getName(), getVacancyCount(category)))
                .toList();
    }

    @Override
    public List<CategoryJobsDto> getJobsCategories() {
        return categoryRepository.findAll()
                .stream()
                .map(category-> modelMapper.map(category,CategoryJobsDto.class))
                .toList();
    }
}
