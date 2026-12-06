
package com.smartcart.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.security.core.Authentication;

import com.smartcart.service.DashboardService;

@Controller
public class AdminController {

    private final DashboardService dashboardService;

    public AdminController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/admin/dashboard")
    public String adminDashboard(
            Authentication authentication,
            Model model) {

        // Check login
        if (authentication == null ||
                !authentication.isAuthenticated()) {
            return "redirect:/login";
        }

        // Check Admin Role
        boolean isAdmin = authentication.getAuthorities()
                .stream()
                .anyMatch(authority ->
                        authority.getAuthority().equals("ROLE_ADMIN"));

        if (!isAdmin) {
            return "redirect:/";
        }

        // Total Products
        model.addAttribute(
                "totalProducts",
                dashboardService.getTotalProducts()
        );

        // Total Customers (excluding ADMIN)
        model.addAttribute(
                "totalCustomers",
                dashboardService.getTotalCustomers()
        );

        return "dashboard";
    }
}
