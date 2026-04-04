package com.example.spring_boot.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.spring_boot.model.User;

public interface UserRepository extends JpaRepository<User, String> {

    List<User> findAll();

    User findByUsername(String username);
}
