package az.edu.itbrains.job.repositories;

import az.edu.itbrains.job.models.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface CompanyRepository extends JpaRepository<Company,Long> {
    @Query("SELECT COALESCE(SUM(j.vacancyCount), 0) FROM Job j WHERE j.company.id = :companyId")
    Integer getVacancyCount(@Param("companyId") Long companyId);
}
