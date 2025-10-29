package com.example.ecommerce.entity;

import jakarta.persistence.*;

@Entity
public class OrderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Product product;

    private double price;

    private int quantity;

    @ManyToOne
    private Order order;

    // Generate getters/setters, constructors, toString()
}
