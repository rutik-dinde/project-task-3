
package com.smartcart.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.smartcart.service.CartService;
import com.smartcart.repository.CartRepository;

@Controller
public class CartController {

    private final CartService cartService;
    private final CartRepository cartRepository;

    public CartController(CartService cartService,
                          CartRepository cartRepository) {
        this.cartService = cartService;
        this.cartRepository = cartRepository;
    }

    @PostMapping("/cart/add")
    public String addToCart(
            @RequestParam Long productId,
            RedirectAttributes redirectAttributes) {

        cartService.addToCart(productId);

        redirectAttributes.addFlashAttribute(
                "message", "Product added to cart successfully!");

        return "redirect:/cart";
    }

    // Display Cart Page
    @GetMapping("/cart")
    public String viewCart(Model model) {

        model.addAttribute("cartItems", cartRepository.findAll());

        return "cart";
    }
}
