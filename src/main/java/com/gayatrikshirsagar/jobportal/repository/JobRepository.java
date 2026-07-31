package com.gayatrikshirsagar.jobportal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;


import com.gayatrikshirsagar.jobportal.entity.Jobs;

public interface JobRepository extends JpaRepository<Jobs, Long> {

    List<Jobs> findByLocation(String location);

    List<Jobs> findByCompany(String company);

    List<Jobs> findByTitleContainingIgnoreCase(String keyword);

}