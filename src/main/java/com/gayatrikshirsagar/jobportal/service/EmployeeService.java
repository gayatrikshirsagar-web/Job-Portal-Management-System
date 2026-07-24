package com.gayatrikshirsagar.jobportal.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gayatrikshirsagar.jobportal.entity.Employee;
import com.gayatrikshirsagar.jobportal.repository.EmployeeRepository;

@Service
public class EmployeeService {
	
	@Autowired
	EmployeeRepository repo;
	
	public Employee saveEmployee(Employee employee) {
		return repo.save(employee);
	}
	
	public List<Employee> getEmployees(){
		return repo.findAll();
	}
	
	public Employee getEmployee(int id) {
		return repo.findById(id).orElse(null);
	}
	
	public Employee updateEmployee(int id, Employee employee) {
		Employee emp=repo.findById(id).orElse(null);
		
		if(emp!=null) {
			emp.setName(employee.getName());
			emp.setEmail(employee.getEmail());
			emp.setDepartment(employee.getDepartment());
			emp.setSalary(employee.getSalary());
			return repo.save(emp);
		}
		return null;
	}
	
	public String deleteEmployee(int id) {
		repo.deleteById(id);
		return "Employee Deleted Successfully!";
	}
}
