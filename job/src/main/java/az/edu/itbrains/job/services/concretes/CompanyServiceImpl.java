package az.edu.itbrains.job.services.concretes;

import az.edu.itbrains.job.dtos.company.CompanyHomeDto;
import az.edu.itbrains.job.dtos.company.CompanyJobsDto;
import az.edu.itbrains.job.models.Company;
import az.edu.itbrains.job.repositories.CompanyRepository;
import az.edu.itbrains.job.services.abstracts.CompanyService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CompanyServiceImpl implements CompanyService {
    private final CompanyRepository companyRepository;
    private final ModelMapper modelMapper;

    @Override
    public Integer getVacancyCount(Company company) {
        return companyRepository.getVacancyCount(company.getId());
    }

    @Override
    public List<CompanyHomeDto> getHomeCompanies() {
        return companyRepository.findAll()
            .stream()
            .map(c-> new CompanyHomeDto(c.getId(), c.getName(),getVacancyCount(c)))
            .toList();
    }

    @Override
    public List<CompanyJobsDto> getJobsCompanies() {
        return companyRepository.findAll()
            .stream()
            .map(company -> modelMapper.map(company, CompanyJobsDto.class))
            .toList();
    }
}
