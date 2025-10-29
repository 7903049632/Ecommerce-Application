package com.example.ecommerce.controller;

import com.example.ecommerce.entity.User;
import com.example.ecommerce.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    @Autowired
    private AuthService authService;

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute User user, Model model) {
        if (authService.isEmailExists(user.getEmail())) {
            model.addAttribute("error", "Email already exists!");
            return "register";
        }
        authService.registerUser(user);
        return "redirect:/login";
    }

    @PostMapping("/login")
    public String loginUser(@ModelAttribute User user, Model model) {
        User loggedInUser = authService.loginUser(user.getEmail(), user.getPassword());
        if (loggedInUser != null) {
            if (loggedInUser.getRole().equalsIgnoreCase("ADMIN")) {
                return "redirect:/admin-dashboard";
            } else {
                return "redirect:/user-dashboard";
            }
        }
        model.addAttribute("error", "Invalid credentials!");
        return "login";
    }
}
