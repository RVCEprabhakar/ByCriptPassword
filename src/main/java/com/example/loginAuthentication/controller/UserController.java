package com.example.loginAuthentication.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.example.loginAuthentication.entity.User;
import com.example.loginAuthentication.repository.UserRepository;

@RestController
@RequestMapping("/auth")
public class UserController {

    @Autowired
    private UserRepository repo;

    @Autowired
    private PasswordEncoder encoder;

    // REGISTER API
    @PostMapping("/register")
    public User register(@RequestBody User user) {

        // encrypt password
        user.setPassword(
                encoder.encode(user.getPassword())
        );

        return repo.save(user);
    }

    // LOGIN API
    @PostMapping("/login")
    public String login(@RequestBody User user) {

        User existingUser =
                repo.findByUsername(user.getUsername());

        if (existingUser != null &&
                encoder.matches(
                        user.getPassword(),
                        existingUser.getPassword()
                )) {

            return "Login Successful ✅";

        } else {

            return "Invalid Username or Password ❌";
        }
    }
}