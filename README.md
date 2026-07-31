# Job Portal Management System

## Overview

The Job Portal Management System is a full-stack web application being developed using Spring Boot, MySQL, and Thymeleaf. It aims to connect job seekers with recruiters by providing a platform where recruiters can post jobs and job seekers can search and apply for them.

This project is being developed as part of my internship preparation to strengthen my Java Full Stack Development skills and build a portfolio-ready application.

---

## Current Progress

### Completed

- Spring Boot project created using Spring Initializr
- Project imported into Eclipse IDE
- Maven dependencies configured
- Git repository initialized
- GitHub repository created
- Lombok configured
- Apache Tomcat configured
- MySQL database connected
- MySQL Workbench installed
- Spring Boot application running successfully
- Employee Entity created
- Spring Data JPA Repository implemented
- Service layer implemented
- REST Controller implemented
- Employee CRUD APIs developed
- CRUD operations tested successfully using Postman

### In Progress

- Thymeleaf integration
- Home page development
- HTML, CSS and Bootstrap integration

---

## Technologies Used

### Backend

- Java 21
- Spring Boot
- Spring MVC
- Spring Data JPA
- Hibernate

### Database

- MySQL
- MySQL Workbench

### Frontend

- HTML5
- CSS3
- Bootstrap 5 (In Progress)
- JavaScript (Planned)
- Thymeleaf (In Progress)

### Tools

- Eclipse IDE
- Maven
- Postman
- Git
- GitHub

---

## Project Structure

```text
jobportal/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/gayatrikshirsagar/jobportal/
│   │   │       ├── controller/
│   │   │       ├── entity/
│   │   │       ├── repository/
│   │   │       ├── service/
│   │   │       └── JobportalApplication.java
│   │   │
│   │   └── resources/
│   │       ├── static/
│   │       ├── templates/
│   │       └── application.properties
│   │
│   └── test/
│
├── pom.xml
├── README.md
```

---

## REST API Endpoints

| Method | Endpoint | Description |
|---------|----------|-------------|
| POST | /employee | Create Employee |
| GET | /employee | Get All Employees |
| GET | /employee/{id} | Get Employee By ID |
| PUT | /employee/{id} | Update Employee |
| DELETE | /employee/{id} | Delete Employee |

---

## Future Enhancements

- Responsive Home Page
- User Registration
- User Login
- Role-Based Authentication
- Admin Dashboard
- Recruiter Dashboard
- Job Posting Module
- Job Search Module
- Apply for Jobs
- Resume Upload
- Profile Management
- Email Notifications
- Spring Security
- Form Validation
- Responsive UI using Bootstrap
- Deployment on Cloud

---

## Author

**Gayatri Vilas Kshirsagar**

B.Tech – Electronics & Telecommunication Engineering

Java Full Stack Developer