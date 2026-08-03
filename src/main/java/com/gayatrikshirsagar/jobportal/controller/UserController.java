package com.gayatrikshirsagar.jobportal.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.gayatrikshirsagar.jobportal.entity.User;
import com.gayatrikshirsagar.jobportal.service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
public class UserController {

    @Autowired
    private UserService userService;

    // =========================
    // Registration
    // =========================

    @GetMapping("/register")
    public String showRegisterPage(Model model) {

        model.addAttribute("user", new User());

        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute User user,
                               Model model) {

        if (userService.emailExists(user.getEmail())) {

            model.addAttribute("error", "Email already registered!");
            model.addAttribute("user", user);

            return "register";
        }

        userService.saveUser(user);

        return "redirect:/login";
    }

    // =========================
    // Login
    // =========================

    @GetMapping("/login")
    public String loginPage() {

        return "login";
    }

    @PostMapping("/login")
    public String loginUser(@RequestParam String email,
                            @RequestParam String password,
                            Model model,
                            HttpSession session) {

        User user = userService.loginUser(email, password);

        if (user != null) {

            // Save logged-in user's email in session
            session.setAttribute("loggedInUser", user.getEmail());

            // Redirect based on role
            if ("RECRUITER".equals(user.getRole())) {

                return "redirect:/recruiter-dashboard";

            } else {

                return "redirect:/dashboard";
            }
        }

        model.addAttribute("error", "Invalid Email or Password");

        return "login";
    }

    // =========================
    // Job Seeker Dashboard
    // =========================

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session,
                            Model model) {

        String email = (String) session.getAttribute("loggedInUser");

        if (email == null) {

            return "redirect:/login";
        }

        User user = userService.getUserByEmail(email);

        model.addAttribute("user", user);

        return "dashboard";
    }

    // =========================
    // Profile
    // =========================

    @GetMapping("/profile")
    public String profile(HttpSession session,
                          Model model) {

        String email = (String) session.getAttribute("loggedInUser");

        if (email == null) {

            return "redirect:/login";
        }

        User user = userService.getUserByEmail(email);

        model.addAttribute("user", user);

        return "profile";
    }

    // =========================
    // Update Profile
    // =========================

    @PostMapping("/profile/update")
    public String updateProfile(@ModelAttribute User user,
                                HttpSession session) {

        String email = (String) session.getAttribute("loggedInUser");

        User existingUser = userService.getUserByEmail(email);

        existingUser.setName(user.getName());
        existingUser.setPhone(user.getPhone());
        existingUser.setCity(user.getCity());
        existingUser.setQualification(user.getQualification());
        existingUser.setSkills(user.getSkills());
        existingUser.setResume(user.getResume());

        userService.updateUser(existingUser);

        return "redirect:/profile";
    }

    // =========================
    // Logout
    // =========================

    @GetMapping("/logout")
    public String logout(HttpSession session) {

        session.invalidate();

        return "redirect:/login";
    }

}