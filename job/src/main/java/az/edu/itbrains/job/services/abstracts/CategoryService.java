package az.edu.itbrains.job.services.abstracts;

import az.edu.itbrains.job.dtos.category.CategoryHomeDto;
import az.edu.itbrains.job.dtos.category.CategoryJobsDto;
import az.edu.itbrains.job.models.Category;

import java.util.List;


public interface CategoryService {
    int getVacancyCount(Category category);
    List<CategoryHomeDto> getHomeCategories();

    List<CategoryJobsDto> getJobsCategories();
}

