package com.gayatrikshirsagar.jobportal.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gayatrikshirsagar.jobportal.entity.Application;
import com.gayatrikshirsagar.jobportal.entity.Jobs;
import com.gayatrikshirsagar.jobportal.entity.User;
import com.gayatrikshirsagar.jobportal.repository.ApplicationRepository;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    // Save application
    public void applyJob(User user, Jobs job) {

        Application application = new Application();

        application.setUser(user);
        application.setJob(job);
        application.setAppliedDate(LocalDate.now());
        application.setStatus("Applied");

        applicationRepository.save(application);
    }

    // Get applications of a user
    public List<Application> getApplications(User user) {

        return applicationRepository.findByUser(user);
    }

    // Delete application
    public void deleteApplication(Long id) {

        applicationRepository.deleteById(id);
    }

}