package com.gayatrikshirsagar.jobportal.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.gayatrikshirsagar.jobportal.entity.Jobs;
import com.gayatrikshirsagar.jobportal.repository.JobRepository;
import com.gayatrikshirsagar.jobportal.service.JobService;

@Controller
public class JobController {

    @Autowired
    private JobService jobService;

    @GetMapping("/jobs")
    public String viewJobs(Model model) {

        model.addAttribute("jobs", jobService.getAllJobs());

        return "jobs";
    }

    @GetMapping("/jobs/{id}")
    public String jobDetails(@PathVariable Long id,
                             Model model) {

        Jobs job = jobService.getJobById(id);

        model.addAttribute("job", job);

        return "job-details";
    }
    
   
  
}