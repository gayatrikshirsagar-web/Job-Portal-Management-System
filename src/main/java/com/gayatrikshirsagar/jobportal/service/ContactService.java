package com.gayatrikshirsagar.jobportal.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gayatrikshirsagar.jobportal.entity.Contact;
import com.gayatrikshirsagar.jobportal.repository.ContactRepository;

@Service
public class ContactService {

    @Autowired
    private ContactRepository contactRepository;

    public void saveMessage(Contact contact) {

        contactRepository.save(contact);
    }

}