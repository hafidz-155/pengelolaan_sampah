package com.sampah.pengelolaan_sampah.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.sampah.pengelolaan_sampah.entity.Sampah;
import com.sampah.pengelolaan_sampah.entity.User;
import com.sampah.pengelolaan_sampah.repository.SampahRepository;
import com.sampah.pengelolaan_sampah.repository.UserRepository;

@Controller
public class SampahController {

    @Autowired
    private SampahRepository sampahRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/user/dashboard")
    public String dashboard(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(required = false) String keyword,
            Model model,
            Authentication authentication
    ) {

        User user =
                userRepository.findByUsername(
                        authentication.getName()
                );

        Pageable pageable = PageRequest.of(page, 5);

        Page<Sampah> listSampah;

        if (keyword != null && !keyword.isEmpty()) {

            listSampah =
                    sampahRepository
                            .findByUserAndNamaContainingIgnoreCase(
                                    user,
                                    keyword,
                                    pageable
                            );

        } else {

            listSampah =
                    sampahRepository.findByUser(
                            user,
                            pageable
                    );
        }

        model.addAttribute(
                "listSampah",
                listSampah
        );

        model.addAttribute(
                "sampah",
                new Sampah()
        );

        model.addAttribute(
                "username",
                authentication.getName()
        );

        model.addAttribute(
                "keyword",
                keyword
        );

        double totalBerat = 0;
        double totalHarga = 0;

        for (Sampah s : listSampah.getContent()) {

            if (s.getBerat() != null) {
                totalBerat += s.getBerat();
            }

            if (s.getHarga() != null) {
                totalHarga += s.getHarga();
            }
        }
        model.addAttribute(
        "username",
        authentication.getName()
        );

        
        model.addAttribute(
                "totalBerat",
                totalBerat
        );

        model.addAttribute(
                "totalHarga",
                totalHarga
        );

        model.addAttribute(
                "totalData",
                listSampah.getTotalElements()
        );

        return "user/dashboard";
    }

    @PostMapping("/sampah/save")
    public String saveSampah(
            @ModelAttribute Sampah sampah,
            Authentication authentication
    ) {

        User user =
                userRepository.findByUsername(
                        authentication.getName()
                );

        sampah.setUser(user);

        sampahRepository.save(sampah);

        return "redirect:/user/dashboard";
    }

    @GetMapping("/sampah/delete/{id}")
    public String deleteSampah(
            @PathVariable Long id,
            Authentication authentication
    ) {

        User user =
                userRepository.findByUsername(
                        authentication.getName()
                );

        Sampah sampah =
                sampahRepository.findById(id)
                        .orElse(null);

        if (sampah != null &&
                sampah.getUser() != null &&
                sampah.getUser().getId().equals(user.getId())) {

            sampahRepository.deleteById(id);
        }

        return "redirect:/user/dashboard";
    }

    @GetMapping("/sampah/edit/{id}")
    public String editSampah(
            @PathVariable Long id,
            Model model,
            Authentication authentication
    ) {

        User user =
                userRepository.findByUsername(
                        authentication.getName()
                );

        Sampah sampah =
                sampahRepository.findById(id)
                        .orElse(null);

        if (sampah == null ||
                sampah.getUser() == null ||
                !sampah.getUser().getId().equals(user.getId())) {

            return "redirect:/user/dashboard";
        }

        Pageable pageable =
                PageRequest.of(0, 5);

        model.addAttribute(
                "sampah",
                sampah
        );

        model.addAttribute(
                "listSampah",
                sampahRepository.findByUser(
                        user,
                        pageable
                )
        );

        model.addAttribute(
                "username",
                authentication.getName()
        );

        model.addAttribute(
                "totalData",
                sampahRepository.findByUser(
                        user,
                        pageable
                ).getTotalElements()
        );

        return "user/dashboard";
    }
}