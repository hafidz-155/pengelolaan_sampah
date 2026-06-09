package com.sampah.pengelolaan_sampah.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.sampah.pengelolaan_sampah.entity.User;
import com.sampah.pengelolaan_sampah.repository.UserRepository;

@Controller
public class AdminUserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/admin/users")
    public String users(Model model) {

        model.addAttribute(
                "users",
                userRepository.findAll()
        );

        model.addAttribute(
                "userForm",
                new User()
        );

        return "admin/users";
    }

    @PostMapping("/admin/users/save")
    public String saveUser(
            @ModelAttribute("userForm") User user
    ) {

        user.setPassword(
                passwordEncoder.encode(
                        user.getPassword()
                )
        );

        userRepository.save(user);

        return "redirect:/admin/users";
    }

    @GetMapping("/admin/users/delete/{id}")
    public String deleteUser(
            @PathVariable Long id
    ) {

        userRepository.deleteById(id);

        return "redirect:/admin/users";
    }

    @GetMapping("/admin/users/role/{id}")
    public String changeRole(
            @PathVariable Long id
    ) {

        User user =
                userRepository.findById(id)
                        .orElse(null);

        if(user != null){

            if(user.getRole().equals("ROLE_ADMIN")){

                user.setRole("ROLE_USER");

            }else{

                user.setRole("ROLE_ADMIN");
            }

            userRepository.save(user);
        }

        return "redirect:/admin/users";
    }
}