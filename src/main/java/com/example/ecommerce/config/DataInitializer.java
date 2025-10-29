package com.example.ecommerce.config;

import com.example.ecommerce.entity.User;
import com.example.ecommerce.entity.Product;
import com.example.ecommerce.repository.UserRepository;
import com.example.ecommerce.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner init(UserRepository userRepo, ProductRepository productRepo, PasswordEncoder encoder) {
        return args -> {
            if (userRepo.count() == 0) {
                User admin = new User();
                admin.setName("Admin");
                admin.setEmail("admin@example.com");
                admin.setPassword(encoder.encode("admin123"));
                admin.setRole("ROLE_ADMIN");
                userRepo.save(admin);
            }

            if (productRepo.count() == 0) {
                Product p = new Product();
                p.setName("Sample Product");
                p.setDescription("Demo item");
                p.setPrice(100.0);
                p.setStock(10);
                productRepo.save(p);
            }
        };
    }
}
