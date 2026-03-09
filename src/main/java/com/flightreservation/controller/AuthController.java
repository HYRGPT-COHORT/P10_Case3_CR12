package com.flightreservation.controller;

import com.flightreservation.exception.EmailAlreadyExistsException;
import com.flightreservation.model.User;
import com.flightreservation.service.UserService;

import javax.servlet.http.HttpSession;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Controller
public class AuthController {

    // LOGGER OBJECT
    private static final Logger logger =
            LoggerFactory.getLogger(AuthController.class);

    @Autowired
    private UserService userService;

    // SIGNUP PAGE
    @GetMapping("/signup")
    public String signupForm(Model model) {

        logger.info("Opening signup page");

        model.addAttribute("user", new User());
        return "signup";
    }

    // REGISTER
    @PostMapping("/signup")
    public String register(
            @Valid @ModelAttribute("user") User user,
            BindingResult result,
            Model model,
            RedirectAttributes redirectAttributes) {

        logger.info("Signup attempt for email: {}", user.getEmail());

        if (result.hasErrors()) {
            logger.warn("Signup validation failed for email: {}", user.getEmail());
            return "signup";
        }

        // PASSWORD FORMAT CHECK
        String password = user.getPassword();

        if (!password.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&]).{6,}$")) {

            logger.warn("Password format invalid for email: {}", user.getEmail());

            model.addAttribute(
                    "passwordError",
                    "Password must be 6+ characters with uppercase, lowercase, number and special character"
            );

            return "signup";
        }

        // DUPLICATE EMAIL CHECK EXCEPTION
        if (userService.emailExists(user.getEmail())) {

            logger.error("Signup failed. Email already exists: {}", user.getEmail());

            throw new EmailAlreadyExistsException("Email already exists");
        }

        userService.register(user);

        logger.info("User registered successfully: {}", user.getEmail());

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Registration successful! Please login."
        );

        return "redirect:/login";
    }

    // LOGIN PAGE
    @GetMapping("/login")
    public String loginForm(Model model) {

        logger.info("Opening login page");

        model.addAttribute("user", new User());

        return "login";
    }

    // LOGIN
    @PostMapping("/login")
    public String login(
            @ModelAttribute("user") User user,
            HttpSession session,
            Model model,
            RedirectAttributes redirectAttributes) {

        logger.info("Login attempt for email: {}", user.getEmail());

        boolean hasError = false;

        // EMAIL VALIDATION
        if (user.getEmail() == null || user.getEmail().trim().isEmpty()) {

            logger.warn("Login failed: Email is empty");

            model.addAttribute("emailError", "Email is required");
            hasError = true;
        }

        // PASSWORD VALIDATION
        if (user.getPassword() == null || user.getPassword().trim().isEmpty()) {

            logger.warn("Login failed: Password is empty");

            model.addAttribute("passwordError", "Password is required");
            hasError = true;
        }

        if (hasError) {
            return "login";
        }

        
        User dbUser = userService.login(user.getEmail(), user.getPassword());

        if (dbUser == null) {

            logger.warn("Invalid login attempt for email: {}", user.getEmail());

            model.addAttribute(
                    "error",
                    "Invalid email or password"
            );

            return "login";
        }

        // LOGIN SUCCESS
        logger.info("Login successful for email: {}", user.getEmail());

        session.setAttribute("loggedUser", dbUser);

        redirectAttributes.addFlashAttribute(
                "loginSuccess",
                "Login successful!"
        );

        // REDIRECT LOGIC
        String redirectUrl = (String) session.getAttribute("redirectAfterLogin");

        if (redirectUrl != null) {

            logger.info("Redirecting user to previous requested page");

            session.removeAttribute("redirectAfterLogin");

            return "redirect:" + redirectUrl;
        }

        // ROLE BASED REDIRECT
        if(dbUser.getRole().equalsIgnoreCase("ADMIN")){

            logger.info("Admin login detected. Redirecting to admin dashboard");

            return "redirect:/admin/dashboard";
        }

        logger.info("User login detected. Redirecting to user dashboard");

        return "redirect:/user-dashboard";
    }
}