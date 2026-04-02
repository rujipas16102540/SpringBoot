package com.example.spring_boot.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.spring_boot.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    // แค่นี้ก็สามารถใช้เมธอด save(), findAll(), findById() ได้เลย
    List<User> findAll();
}
