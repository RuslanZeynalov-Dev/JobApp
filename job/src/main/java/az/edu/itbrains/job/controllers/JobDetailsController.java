package az.edu.itbrains.job.controllers;

import az.edu.itbrains.job.services.abstracts.JobService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
@RequiredArgsConstructor
public class JobDetailsController {
    private final JobService jobService;

    @GetMapping("/job/{id}")
    public String jobDetails(@PathVariable("id") Long id, Model model){
        model.addAttribute("job",jobService.getJobDetails(id));
        return "job_details";
    }
}
