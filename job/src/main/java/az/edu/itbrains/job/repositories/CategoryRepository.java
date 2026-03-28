package az.edu.itbrains.job.repositories;

import az.edu.itbrains.job.models.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CategoryRepository extends JpaRepository<Category,Long> {
    @Query("SELECT COALESCE(SUM(j.vacancyCount), 0) FROM Job j WHERE j.category.id = :categoryId")
    Integer getVacancyCount(@Param("categoryId") Long categoryId);
}
