package az.edu.itbrains.job.controllers;

import az.edu.itbrains.job.services.abstracts.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class HomeController {
    private final JobService jobService;
    private final BannerService bannerService;
    private final CompanyService companyService;
    private final LocationService locationService;
    private final CategoryService categoryService;
    private final CandidateService candidateService;
    private final TestimonialService testimonialService;

    @GetMapping({"/home", "/"})
    public String index(Model model) {
        model.addAttribute("banner",bannerService.getHomeBanner())
                .addAttribute("locations",locationService.getHomeLocations())
                .addAttribute("categories",categoryService.getHomeCategories())
                .addAttribute("jobs",jobService.getHomeJobs())
                .addAttribute("candidates",candidateService.getHomeCandidates())
                .addAttribute("companies",companyService.getHomeCompanies())
                .addAttribute("testimonials", testimonialService.getHomeTestimonials());
        return "index";
    }
}
