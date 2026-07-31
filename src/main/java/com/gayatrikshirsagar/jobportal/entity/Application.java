package com.gayatrikshirsagar.jobportal.entity;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;


    @ManyToOne
    @JoinColumn(name = "job_id")
    private Jobs job;


    private String applicantName;

    private String email;

    private String company;

    private String jobTitle;

    private LocalDate appliedDate;

    private String status;


    public Application() {

    }

}