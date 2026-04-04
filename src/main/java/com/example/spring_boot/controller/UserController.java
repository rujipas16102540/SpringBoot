package com.example.spring_boot.controller;

import java.util.List;
import java.util.UUID;

import org.antlr.v4.runtime.misc.Utils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.spring_boot.model.Education;
import com.example.spring_boot.model.Experience;
import com.example.spring_boot.model.Guild;
import com.example.spring_boot.model.Interest;
import com.example.spring_boot.model.Skill;
import com.example.spring_boot.model.User;
import com.example.spring_boot.repository.UserRepository;

import tools.jackson.databind.ObjectMapper;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:4200")
public class UserController {

    @Autowired
    private UserRepository userRepo;

    @GetMapping("/findByUsername/{username}")
    public User getAllUsers(@PathVariable String username) {
        User result = null;
        try {
            result = userRepo.findByUsername(username);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    @Transactional
    @PostMapping("/addUpdateUserInfo")
    public String addUpdateUserInfo(@RequestBody User user) {
        String status = "Save Fail";
        try {
            if (user.getId() == null) {
                user.setId(UUID.randomUUID().toString());
            } else {
                if (userRepo.existsById(user.getId())) {
                    userRepo.deleteById(user.getId());
                    userRepo.flush();
                }
            }

            if (user.getContack() != null) {
                if (user.getContack().getId() == null) {
                    user.getContack().setId(UUID.randomUUID().toString());
                }
                user.getContack().setUser(user);
            }

            if (user.getSkills() != null) {
                for (Skill skill : user.getSkills()) {
                    if (skill.getId() == null) {
                        skill.setId(UUID.randomUUID().toString());
                    }
                    skill.setUser(user);
                }
            }

            if (user.getInterests() != null) {
                for (Interest interest : user.getInterests()) {
                    if (interest.getId() == null) {
                        interest.setId(UUID.randomUUID().toString());
                    }
                    interest.setUser(user);
                }
            }

            if (user.getExperiences() != null) {
                for (Experience experience : user.getExperiences()) {
                    if (experience.getId() == null) {
                        experience.setId(UUID.randomUUID().toString());
                    }
                    experience.setUser(user);
                }
            }

            if (user.getEducations() != null) {
                for (Education education : user.getEducations()) {
                    if (education.getId() == null) {
                        education.setId(UUID.randomUUID().toString());
                    }
                    education.setUser(user);
                }
            }

            if (user.getGuilds() != null) {
                for (Guild guild : user.getGuilds()) {
                    if (guild.getId() == null) {
                        guild.setId(UUID.randomUUID().toString());
                    }
                    guild.setUser(user);
                }
            }

            System.err.println("user : " + new ObjectMapper().writeValueAsString(user));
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
            userRepo.deleteAll();
            status = "Clear Success";
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }
}
