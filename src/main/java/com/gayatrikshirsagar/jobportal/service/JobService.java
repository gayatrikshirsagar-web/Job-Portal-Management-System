package com.gayatrikshirsagar.jobportal.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.gayatrikshirsagar.jobportal.entity.Jobs;
import com.gayatrikshirsagar.jobportal.repository.JobRepository;

@Service
public class JobService {

    @Autowired
    private JobRepository jobRepository;

    public List<Jobs> getAllJobs() {
        return jobRepository.findAll();
    }

    public Jobs getJobById(Long id) {
        return jobRepository.findById(id).orElse(null);
    }

    public Jobs saveJob(Jobs job) {
        return jobRepository.save(job);
    }

    public void deleteJob(Long id) {
        jobRepository.deleteById(id);
    }
}
