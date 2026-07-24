package com.gayatrikshirsagar.jobportal.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gayatrikshirsagar.jobportal.entity.Employee;

public interface  EmployeeRepository extends JpaRepository<Employee,Integer> {

}
