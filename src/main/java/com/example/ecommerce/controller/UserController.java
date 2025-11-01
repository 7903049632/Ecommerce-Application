package com.example.ecommerce.controller;

import com.example.ecommerce.entity.Product;
import com.example.ecommerce.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class UserController {

    @Autowired
    private ProductService productService;

    @GetMapping("/user/dashboard")
    public String userDashboard(Model model) {
        List<Product> products = productService.getAllProducts();
        model.addAttribute("products", products);
        return "user-dashboard";
    }

//    @GetMapping("/cart")
//    public String cartPage() {
//        return "cart";
//    }

    @GetMapping("/checkout")
    public String checkoutPage() {
        return "checkout";
    }
}
