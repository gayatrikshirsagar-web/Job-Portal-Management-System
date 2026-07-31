package com.gayatrikshirsagar.jobportal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gayatrikshirsagar.jobportal.entity.Application;
import com.gayatrikshirsagar.jobportal.entity.User;

public interface ApplicationRepository extends JpaRepository<Application, Long> {

    List<Application> findByUser(User user);

}