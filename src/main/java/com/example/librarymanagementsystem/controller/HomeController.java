package com.example.librarymanagementsystem.controller;

import com.example.librarymanagementsystem.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.security.Principal;

@Controller
public class HomeController {

    private final UserRepository userRepository;

    public HomeController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/")
    public String home(Principal principal, Model model) {
        userRepository.findByEmail(principal.getName())
                .ifPresent(u -> model.addAttribute("displayName", u.getUsername()));
        return "home";
    }
}
