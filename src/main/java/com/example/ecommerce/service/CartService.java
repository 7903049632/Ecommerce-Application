package com.example.ecommerce.service;

import com.example.ecommerce.entity.Cart;
import com.example.ecommerce.entity.Product;
import com.example.ecommerce.entity.User;
import com.example.ecommerce.repository.CartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepository;

    // Get all cart items for a user
    public List<Cart> getCartByUser(User user) {
        return cartRepository.findByUser(user);
    }

    // Add product to cart
    public Cart addToCart(User user, Product product, int qty) {
        Cart cart = new Cart();
        cart.setUser(user);
        cart.setProduct(product);
        cart.setQuantity(qty);
        return cartRepository.save(cart);
    }

    // Remove a product from cart
    public void removeFromCart(Long cartId) {
        cartRepository.deleteById(cartId);
    }

    // Clear entire cart for a user
    public void clearCart(User user) {
        cartRepository.deleteByUser(user);
    }
}
