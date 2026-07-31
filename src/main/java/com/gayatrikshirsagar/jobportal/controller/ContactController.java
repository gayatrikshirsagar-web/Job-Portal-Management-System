package com.gayatrikshirsagar.jobportal.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.gayatrikshirsagar.jobportal.entity.Contact;
import com.gayatrikshirsagar.jobportal.service.ContactService;

@Controller
public class ContactController {

    @Autowired
    private ContactService contactService;

    @GetMapping("/contact")
    public String contactPage(Model model) {

        model.addAttribute("contact", new Contact());

        return "contact";
    }

    @PostMapping("/contact")
    public String saveMessage(@ModelAttribute Contact contact) {

        contactService.saveMessage(contact);

        return "contact-success";
    }

}