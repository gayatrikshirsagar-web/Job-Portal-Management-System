package com.gayatrikshirsagar.jobportal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.gayatrikshirsagar.jobportal.entity.Contact;

public interface ContactRepository extends JpaRepository<Contact, Long>{

}