
package com.smartcart.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.smartcart.entity.CartItem;
import com.smartcart.repository.CartRepository;

@Controller
public class CheckoutController {

    private final CartRepository cartRepository;

    public CheckoutController(CartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    @GetMapping("/checkout")
    public String checkout(Model model, Principal principal) {

        List<CartItem> cartItems = cartRepository.findAll();

        double total = cartItems.stream()
                .mapToDouble(item ->
                    item.getPrice() * item.getQuantity())
                .sum();

        model.addAttribute("cartItems", cartItems);
        model.addAttribute("total", total);
        model.addAttribute("email", principal.getName());

        return "checkout";
    }
}
