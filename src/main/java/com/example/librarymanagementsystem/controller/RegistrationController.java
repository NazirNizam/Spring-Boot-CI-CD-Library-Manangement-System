package com.example.librarymanagementsystem.controller;

import com.example.librarymanagementsystem.dto.RegistrationDto;
import com.example.librarymanagementsystem.exception.RegistrationException;
import com.example.librarymanagementsystem.service.UserService;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class RegistrationController {

    private final UserService userService;

    public RegistrationController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/register")
    public String showForm(Model model) {
        model.addAttribute("registrationDto", new RegistrationDto());
        return "register";
    }

    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("registrationDto") RegistrationDto registrationDto, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "register";
        }

        try {
            userService.register(registrationDto);
        } catch (RegistrationException e) {
            bindingResult.rejectValue(e.getField(), "registration.error", e.getMessage());
            return "register";
        }
        return "redirect:/login?registered";
    }

}