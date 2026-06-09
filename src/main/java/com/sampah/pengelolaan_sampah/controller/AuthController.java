package com.sampah.pengelolaan_sampah.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.sampah.pengelolaan_sampah.entity.User;
import com.sampah.pengelolaan_sampah.repository.UserRepository;

@Controller
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(
            @RequestParam String nama,
            @RequestParam String username,
            @RequestParam String password
    ) {

        User user = new User();

        user.setNama(nama);
        user.setUsername(username);

        user.setPassword(
                passwordEncoder.encode(password)
        );

        // Semua yang register otomatis USER
        user.setRole("USER");

        userRepository.save(user);

        return "redirect:/login";
    }
}