package com.example.librarymanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.ui.Model;

import com.example.librarymanagement.service.AuthService;
import com.example.librarymanagement.dto.LoginRequest;

@Controller
//@RequestMapping("/user")
public class LoginController {

    private final AuthService authService;

    public LoginController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(
            @ModelAttribute LoginRequest request,
            Model model) {

        boolean authenticated = authService.login(
                request.getUsername(),
                request.getPassword()
        );

        if (authenticated) {
            return "redirect:/home";
        }

        model.addAttribute("error", "Invalid username or password");
        return "login";
    }

    @GetMapping("/home")
    public String showHomePage() {
        return "home";
    }


}

