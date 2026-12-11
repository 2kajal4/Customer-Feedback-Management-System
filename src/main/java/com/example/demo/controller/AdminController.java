
package com.example.demo.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.entity.Feedback;
import com.example.demo.entity.User;
import com.example.demo.service.FeedbackService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final FeedbackService feedbackService;

    public AdminController(FeedbackService feedbackService) {
        this.feedbackService = feedbackService;
    }

    // Check whether the logged-in user is ADMIN
    private boolean isAdmin(HttpSession session) {

        User user = (User) session.getAttribute("loggedUser");

        return user != null && "ADMIN".equals(user.getRole());
    }

    // Admin dashboard
    @GetMapping("/dashboard")
    public String dashboard(Model model, HttpSession session) {

        if (!isAdmin(session)) {
            User user = (User) session.getAttribute("loggedUser");

            if (user == null) {
                return "redirect:/login";
            }

            return "redirect:/feedback";
        }

        List<Feedback> feedbacks = feedbackService.getAllFeedback();

        model.addAttribute("feedbacks", feedbacks);

        return "admin-dashboard";
    }

    // Edit feedback page
    @GetMapping("/edit/{id}")
    public String editFeedback(
            @PathVariable Long id,
            Model model,
            HttpSession session) {

        if (!isAdmin(session)) {
            User user = (User) session.getAttribute("loggedUser");

            if (user == null) {
                return "redirect:/login";
            }

            return "redirect:/feedback";
        }

        Feedback feedback = feedbackService.getFeedbackById(id);

        if (feedback == null) {
            return "redirect:/admin/dashboard";
        }

        model.addAttribute("feedback", feedback);

        return "edit-feedback";
    }

    // Update feedback with validation
    @PostMapping("/update")
    public String updateFeedback(
            @Valid Feedback feedback,
            BindingResult result,
            Model model,
            HttpSession session) {

        if (!isAdmin(session)) {
            User user = (User) session.getAttribute("loggedUser");

            if (user == null) {
                return "redirect:/login";
            }

            return "redirect:/feedback";
        }

        // Check validation errors
        if (result.hasErrors()) {

            model.addAttribute("feedback", feedback);
            model.addAttribute("errors", result.getFieldErrors());

            return "edit-feedback";
        }

        // Fetch existing feedback from database
        Feedback existingFeedback =
                feedbackService.getFeedbackById(feedback.getId());

        if (existingFeedback == null) {
            return "redirect:/admin/dashboard";
        }

        // Update only the message
        existingFeedback.setMessage(feedback.getMessage());

        // Preserve original name and email
        feedbackService.saveFeedback(existingFeedback);

        return "redirect:/admin/dashboard";
    }

    // Delete feedback using POST
    @PostMapping("/delete/{id}")
    public String deleteFeedback(
            @PathVariable Long id,
            HttpSession session) {

        if (!isAdmin(session)) {
            User user = (User) session.getAttribute("loggedUser");

            if (user == null) {
                return "redirect:/login";
            }

            return "redirect:/feedback";
        }

        feedbackService.deleteFeedback(id);

        return "redirect:/admin/dashboard";
    }
}
