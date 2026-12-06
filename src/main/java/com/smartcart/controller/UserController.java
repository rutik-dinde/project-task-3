
package com.smartcart.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.smartcart.entity.User;
import com.smartcart.service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Open Registration Page
    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    // Save Registration
    @PostMapping("/register")
    public String registerUser(
            @ModelAttribute User user,
            @RequestParam String confirmPassword,
            Model model) {

        if (user.getPassword() == null ||
                user.getPassword().length() < 8) {

            model.addAttribute("error",
                    "Password must contain at least 8 characters!");

            return "register";
        }

        String result = userService.register(user, confirmPassword);

        if (!result.equals("success")) {
            model.addAttribute("error", result);
            return "register";
        }

        return "redirect:/login?registered";
    }

    // Open Login Page
    @GetMapping("/login")
    public String loginPage(HttpSession session) {

        if (session.getAttribute("loggedInUser") != null) {
            return "redirect:/";
        }

        return "login";
    }

    // Verify Login
    @PostMapping("/login")
    public String loginUser(
            @RequestParam String email,
            @RequestParam String password,
            HttpSession session,
            Model model) {

        User user = userService.login(email, password);

        if (user == null) {

            model.addAttribute("error",
                    "Invalid email or password!");

            return "login";
        }

        // Store user details in session
        session.setAttribute("loggedInUser", user.getId());
        session.setAttribute("userName", user.getFullName());
        session.setAttribute("userRole", user.getRole());

        // Role-based redirect
        if ("ADMIN".equalsIgnoreCase(user.getRole())) {
            return "redirect:/admin/dashboard";
        }

        return "redirect:/";
    }

    // Logout
    @PostMapping("/logout")
    public String logout(HttpSession session) {

        session.invalidate();

        return "redirect:/login?logout";
    }
}
