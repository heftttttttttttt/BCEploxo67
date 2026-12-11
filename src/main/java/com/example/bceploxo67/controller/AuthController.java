package com.example.bceploxo67.controller;

import com.example.bceploxo67.model.UserModel;
import com.example.bceploxo67.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    @Autowired private UserRepository userRepository;
    @Autowired private PasswordEncoder passwordEncoder;

    @GetMapping("/registration")
    public String registrationPage(Model model) {
        model.addAttribute("user", new UserModel());
        return "registration";
    }

    @PostMapping("/registration")
    public String registerUser(@Valid @ModelAttribute("user") UserModel user,
                               BindingResult result) {
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            result.rejectValue("username", "error.user", "Логин уже занят");
        }
        if (result.hasErrors()) return "registration";

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setIdRole(2);
        if (user.getStatus() == null) user.setStatus("Активен");

        userRepository.save(user);
        return "redirect:/login?registered=true";
    }
}