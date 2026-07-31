package com.gayatrikshirsagar.jobportal.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gayatrikshirsagar.jobportal.entity.User;
import com.gayatrikshirsagar.jobportal.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public boolean emailExists(String email) {

        return userRepository.findByEmail(email) != null;
    }


    public User saveUser(User user) {
        return userRepository.save(user);
    }
    
    public User loginUser(String email, String password) {

        User user = userRepository.findByEmail(email);

        if (user != null && user.getPassword().equals(password)) {
            return user;
        }

        return null;
    }
    
    public User getUserByEmail(String email)
    {
        return userRepository.findByEmail(email);
    }
    public User updateUser(User user)
    {
        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}