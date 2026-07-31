package com.gayatrikshirsagar.jobportal.controller;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.gayatrikshirsagar.jobportal.entity.Application;
import com.gayatrikshirsagar.jobportal.entity.Jobs;
import com.gayatrikshirsagar.jobportal.entity.User;
import com.gayatrikshirsagar.jobportal.service.ApplicationService;
import com.gayatrikshirsagar.jobportal.service.JobService;
import com.gayatrikshirsagar.jobportal.service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
public class ApplicationController {

    @Autowired
    private ApplicationService applicationService;

    @Autowired
    private JobService jobService;

    @Autowired
    private UserService userService;


    @PostMapping("/apply/{jobId}")
    public String applyJob(@PathVariable Long jobId,
                           HttpSession session) {

        String email = (String) session.getAttribute("loggedInUser");

        if (email == null) {
            return "redirect:/login";
        }

        User user = userService.getUserByEmail(email);

        Jobs job = jobService.getJobById(jobId);

        applicationService.applyJob(user, job);

        return "application-success";
    }
    @GetMapping("/applications")
    public String applications(Model model, HttpSession session) {


        String email = (String) session.getAttribute("loggedInUser");


        User user = userService.getUserByEmail(email);


        model.addAttribute(
                "applications",
                applicationService.getApplications(user)
        );


        return "applications";
    }
}