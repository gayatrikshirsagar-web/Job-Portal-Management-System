package com.gayatrikshirsagar.jobportal.controller;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.gayatrikshirsagar.jobportal.entity.Jobs;
import com.gayatrikshirsagar.jobportal.entity.User;
import com.gayatrikshirsagar.jobportal.service.JobService;
import com.gayatrikshirsagar.jobportal.service.UserService;

import jakarta.servlet.http.HttpSession;


@Controller
public class RecruiterController {


    @Autowired
    private UserService userService;


    @Autowired
    private JobService jobService;



    // ===========================
    // Recruiter Dashboard
    // ===========================

    @GetMapping("/recruiter-dashboard")
    public String recruiterDashboard(HttpSession session,
                                     Model model) {


        String email = (String) session.getAttribute("loggedInUser");


        if(email == null) {
            return "redirect:/login";
        }


        User user = userService.getUserByEmail(email);


        model.addAttribute("user", user);


        return "recruiter-dashboard";
    }





    // ===========================
    // Open Post Job Page
    // ===========================

    @GetMapping("/recruiter/post-job")
    public String postJobPage(Model model,
                              HttpSession session) {


        String email = (String) session.getAttribute("loggedInUser");


        if(email == null) {
            return "redirect:/login";
        }


        model.addAttribute("job", new Jobs());


        return "post-job";
    }






    // ===========================
    // Save Posted Job
    // ===========================

    @PostMapping("/recruiter/post-job")
    public String saveJob(@ModelAttribute Jobs job,
                          HttpSession session) {


        String email = (String) session.getAttribute("loggedInUser");


        if(email == null) {
            return "redirect:/login";
        }


        job.setPostedDate(LocalDate.now());


        jobService.saveJob(job);


        return "redirect:/recruiter/jobs";
    }







    // ===========================
    // View All Posted Jobs
    // ===========================

    @GetMapping("/recruiter/jobs")
    public String recruiterJobs(Model model,
                                HttpSession session) {


        String email = (String) session.getAttribute("loggedInUser");


        if(email == null) {
            return "redirect:/login";
        }


        model.addAttribute("jobs",
                jobService.getAllJobs());


        return "posted-jobs"; 
    }







    // ===========================
    // Job Details
    // ===========================

    @GetMapping("/recruiter/jobs/{id}")
    public String jobDetails(@PathVariable Long id,
                             Model model) {


        Jobs job = jobService.getJobById(id);


        model.addAttribute("job", job);


        return "job-details";
    }








    // ===========================
    // Edit Job
    // ===========================

    @GetMapping("/recruiter/edit-job/{id}")
    public String editJob(@PathVariable Long id,
                          Model model) {


        Jobs job = jobService.getJobById(id);


        model.addAttribute("job", job);


        return "edit-job";
    }







    // ===========================
    // Update Job
    // ===========================

    @PostMapping("/recruiter/update-job")
    public String updateJob(@ModelAttribute Jobs job) {


        jobService.saveJob(job);


        return "redirect:/recruiter/jobs";
    }







    // ===========================
    // Delete Job
    // ===========================

    @GetMapping("/recruiter/delete-job/{id}")
    public String deleteJob(@PathVariable Long id) {


        jobService.deleteJob(id);


        return "redirect:/recruiter/jobs";
    }







    // ===========================
    // Applications
    // ===========================

    @GetMapping("/recruiter/applications")
    public String recruiterApplications(HttpSession session) {


        String email = (String) session.getAttribute("loggedInUser");


        if(email == null) {
            return "redirect:/login";
        }


        return "recruiter-applications";
    }







  


}