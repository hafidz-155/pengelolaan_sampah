package com.sampah.pengelolaan_sampah.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.sampah.pengelolaan_sampah.repository.SampahRepository;
import com.sampah.pengelolaan_sampah.repository.UserRepository;

@Controller
public class AdminController {

    @Autowired
    private SampahRepository sampahRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/admin/dashboard")
    public String adminDashboard(
            Model model,
            Authentication authentication
    ) {

        model.addAttribute(
                "username",
                authentication.getName()
        );

        model.addAttribute(
                "listSampah",
                sampahRepository.findAll()
        );

        model.addAttribute(
                "listUser",
                userRepository.findAll()
        );

        model.addAttribute(
                "totalData",
                sampahRepository.count()
        );

        model.addAttribute(
                "totalBerat",
                sampahRepository.totalBerat() == null
                        ? 0
                        : sampahRepository.totalBerat()
        );

        model.addAttribute(
                "totalHarga",
                sampahRepository.totalHarga() == null
                        ? 0
                        : sampahRepository.totalHarga()
        );

        return "admin/dashboard";
    }

    @GetMapping("/admin/user/delete/{id}")
    public String deleteUser(
            @PathVariable Long id
    ) {

        userRepository.deleteById(id);

        return "redirect:/admin/dashboard";
    }
}