package com.sampah.pengelolaan_sampah.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RoleController {

    @GetMapping("/redirect")
    public String redirectDashboard() {

        return "redirect:/user/dashboard";
    }

    @GetMapping("/admin/home")
    public String adminHome() {

        return "admin/dashboard";
    }
}