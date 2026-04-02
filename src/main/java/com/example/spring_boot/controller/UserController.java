package com.example.spring_boot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.spring_boot.model.User;
import com.example.spring_boot.repository.UserRepository;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:4200")
public class UserController {

    @Autowired
    private UserRepository userRepo;

    @GetMapping("/all")
    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    @Transactional
    @PostMapping("/addUpdateUserInfo")
    public String addUpdateUserInfo(@RequestBody User user) {
        String status = "Save Fail";
        try {
            userRepo.save(user);
            status = "Save Success";
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    @Transactional
    @GetMapping("/clearAll")
    public String clearAllUsers() {
        String status = "Clear Fail";
        try {
            userRepo.deleteAll();;
            status = "Clear Success";
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }
}
