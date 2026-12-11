
package com.example.demo.controller;

import com.example.demo.entity.Feedback;
import com.example.demo.entity.User;
import com.example.demo.service.FeedbackService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class FeedbackController {

    private final FeedbackService feedbackService;

    public FeedbackController(FeedbackService feedbackService) {
        this.feedbackService = feedbackService;
    }

    // Open feedback page
    @GetMapping("/feedback")
    public String feedbackPage(
            Model model,
            HttpSession session) {

        User user = (User) session.getAttribute("loggedUser");

        if (user == null) {
            return "redirect:/login";
        }

        Feedback feedback = new Feedback();

        // Automatically fill logged-in user's details
        feedback.setName(user.getUsername());
        feedback.setEmail(user.getEmail());

        model.addAttribute("feedback", feedback);

        return "feedback";
    }

    // Submit feedback with validation
    @PostMapping("/feedback")
    public String submitFeedback(
            @Valid Feedback feedback,
            BindingResult result,
            Model model,
            HttpSession session) {

        User user = (User) session.getAttribute("loggedUser");

        if (user == null) {
            return "redirect:/login";
        }

        // Always use logged-in user's details
        feedback.setName(user.getUsername());
        feedback.setEmail(user.getEmail());

        // Check validation errors
        if (result.hasErrors()) {

            model.addAttribute("feedback", feedback);
            model.addAttribute("errors", result.getFieldErrors());

            return "feedback";
        }

        // Save feedback
        feedbackService.saveFeedback(feedback);

        model.addAttribute(
                "message",
                "Feedback submitted successfully!"
        );

        model.addAttribute("submittedFeedback", feedback);

        return "feedback-success";
    }
}
