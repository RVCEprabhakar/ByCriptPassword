package com.example.loginAuthentication.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.loginAuthentication.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByUsername(String username);
}