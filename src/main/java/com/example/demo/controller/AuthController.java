
package com.example.demo.controller;

import com.example.demo.entity.User;
import com.example.demo.service.UserService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    // Open registration page
    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    // Register new user
    @PostMapping("/register")
    public String registerUser(
            @Valid User user,
            BindingResult result,
            Model model) {

        // Check validation errors
        if (result.hasErrors()) {
            model.addAttribute("user", user);
            model.addAttribute("errors", result.getFieldErrors());
            return "register";
        }

        // Normalize username
        user.setUsername(user.getUsername().trim().toLowerCase());

        // Normalize email
        user.setEmail(user.getEmail().trim().toLowerCase());

        // Check duplicate username
        if (userService.existsByUsername(user.getUsername())) {

            model.addAttribute("user", user);
            model.addAttribute("usernameError",
                    "Username is already taken. Please choose another.");

            return "register";
        }

        // Check duplicate email
        if (userService.existsByEmail(user.getEmail())) {

            model.addAttribute("user", user);
            model.addAttribute("emailError",
                    "Email is already registered. Please use another email.");

            return "register";
        }

        // Set default role
        user.setRole("USER");

        // Save user
        userService.saveUser(user);

        return "redirect:/login";
    }

    // Open login page
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    // Login user
    @PostMapping("/login")
    public String loginUser(
            @RequestParam String username,
            @RequestParam String password,
            Model model,
            HttpSession session) {

        User user = userService.loginUser(
                username.trim().toLowerCase(),
                password
        );

        if (user == null) {

            model.addAttribute("error",
                    "Invalid username or password");

            return "login";
        }

        // Store logged-in user in session
        session.setAttribute("loggedUser", user);

        // Redirect according to role
        if ("ADMIN".equals(user.getRole())) {
            return "redirect:/admin/dashboard";
        }

        return "redirect:/feedback";
    }

    // Logout user
    @GetMapping("/logout")
    public String logout(HttpSession session) {

        session.invalidate();

        return "redirect:/login";
    }
}
