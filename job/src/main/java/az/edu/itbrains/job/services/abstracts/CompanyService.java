package az.edu.itbrains.job.services.abstracts;

import az.edu.itbrains.job.dtos.company.CompanyHomeDto;
import az.edu.itbrains.job.dtos.company.CompanyJobsDto;
import az.edu.itbrains.job.models.Company;

import java.util.List;

public interface CompanyService {
    Integer getVacancyCount(Company company);
    List<CompanyHomeDto> getHomeCompanies();

    List<CompanyJobsDto> getJobsCompanies();
}