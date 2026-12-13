package com.example.librarymanagementsystem.service;

import com.example.librarymanagementsystem.dto.RegistrationDto;
import com.example.librarymanagementsystem.entity.User;
import com.example.librarymanagementsystem.exception.RegistrationException;
import com.example.librarymanagementsystem.repository.UserRepository;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public void register(RegistrationDto registrationDto) {
        String email = registrationDto.getEmail().trim().toLowerCase();
        String username = registrationDto.getUsername().trim();
        String password = registrationDto.getPassword();
        String confirmPassword = registrationDto.getConfirmPassword();

        if (userRepository.existsByEmail(email)) {
            throw new RegistrationException("email", "That email is already registered");
        }

        if (!password.equals(confirmPassword)) {
            throw new RegistrationException("confirmPassword", "Passwords do not match");
        }

        User user = new User();
        user.setEmail(email);
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole("MEMBER");

        try  {
            userRepository.save(user);
        } catch (DataIntegrityViolationException e) {
            throw new RegistrationException("email", "This email is already registered");
        }
    }
}

