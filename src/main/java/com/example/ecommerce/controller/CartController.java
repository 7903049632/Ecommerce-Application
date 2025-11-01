package com.example.ecommerce.controller;

import com.example.ecommerce.entity.Cart;
import com.example.ecommerce.entity.Product;
import com.example.ecommerce.entity.User;
import com.example.ecommerce.repository.ProductRepository;
import com.example.ecommerce.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@Controller
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private ProductRepository productRepository;

    // ✅ Show user's cart
    @GetMapping
    public String viewCart(Model model, Principal principal) {
        // For now, we'll mock the user (until login integration)
        User user = new User();
        user.setId(1L); // temporary
        List<Cart> cartItems = cartService.getCartByUser(user);
        model.addAttribute("cartItems", cartItems);
        return "cart";
    }

    // ✅ Add product to cart
    @PostMapping("/add")
    public String addToCart(@RequestParam Long productId) {
        Product product = productRepository.findById(productId).orElse(null);
        if (product == null) return "redirect:/user/dashboard";

        User user = new User(); // mock user
        user.setId(1L);
        cartService.addToCart(user, product, 1);
        return "redirect:/cart";
    }

    // ✅ Remove from cart
    @GetMapping("/remove/{id}")
    public String removeItem(@PathVariable Long id) {
        cartService.removeFromCart(id);
        return "redirect:/cart";
    }
}
