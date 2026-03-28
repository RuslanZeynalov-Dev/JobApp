package az.edu.itbrains.job.controllers;

import az.edu.itbrains.job.services.abstracts.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class JobsController {
    private final JobService jobService;
    private final LocationService locationService;
    private final CategoryService categoryService;
    private final JobTypeService jobTypeService;
    private final CompanyService companyService;

    @GetMapping("/jobs")
    public String jobs(String search, String category, String company, String location, String jobType, Model model){
        model.addAttribute("jobs", jobService.getJobDtos(search, category, company, location, jobType))
                .addAttribute("categories", categoryService.getJobsCategories())
                .addAttribute("locations", locationService.getJobsLocations())
                .addAttribute("companies", companyService.getJobsCompanies())
                .addAttribute("jobTypes", jobTypeService.getJobTypes())
                .addAttribute("search",search)
                .addAttribute("catg",category)
                .addAttribute("comp",company)
                .addAttribute("loct",location)
                .addAttribute("jobT",jobType);

        return "jobs";
    }
}