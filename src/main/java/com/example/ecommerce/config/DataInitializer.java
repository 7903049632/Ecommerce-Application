package com.example.ecommerce;

import com.example.ecommerce.entity.Product;
import com.example.ecommerce.repository.ProductRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer {

    @Autowired
    private ProductRepository productRepository;

    @PostConstruct
    public void init() {
        if (productRepository.count() == 0) {
            Product p1 = new Product();
            p1.setName("Smartphone");
            p1.setPrice(15000);
            p1.setDescription("Latest Android 5G smartphone");
            p1.setImageUrl("/images/phone.jpg");

            Product p2 = new Product();
            p2.setName("Laptop");
            p2.setPrice(55000);
            p2.setDescription("Powerful laptop for coding");
            p2.setImageUrl("/images/laptop.jpg");

            Product p3 = new Product();
            p3.setName("Smart Watch");
            p3.setPrice(4000);
            p3.setDescription("Track your fitness goals");
            p3.setImageUrl("/images/watch.jpg");

            productRepository.save(p1);
            productRepository.save(p2);
            productRepository.save(p3);
        }
    }
}
