package com.example.demo.service;

import com.example.demo.model.CartItem;
import com.example.demo.model.Sneaker;
import com.example.demo.repository.CartItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CartService {
    
    private final CartItemRepository cartItemRepository;
    private final SneakerService sneakerService;
    
    public List<CartItem> getCartItems(String sessionId) {
        return cartItemRepository.findBySessionId(sessionId);
    }
    
    public void addToCart(Long sneakerId, String sessionId, Integer quantity, String size) {
        Sneaker sneaker = sneakerService.getSneakerById(sneakerId);
        if (sneaker == null) {
            throw new RuntimeException("Sneaker not found");
        }
        
        // Check if item already exists in cart
        List<CartItem> existingItems = cartItemRepository.findBySessionId(sessionId);
        for (CartItem item : existingItems) {
            if (item.getSneaker().getId().equals(sneakerId) && 
                item.getSelectedSize().equals(size)) {
                // Update quantity
                item.setQuantity(item.getQuantity() + quantity);
                cartItemRepository.save(item);
            }
        }
        
        // Create new cart item
        CartItem cartItem = CartItem.builder()
                .sneaker(sneaker)
                .quantity(quantity)
                .selectedSize(size)
                .itemPrice(sneaker.getPrice())
                .sessionId(sessionId)
                .build();

        cartItemRepository.save(cartItem);
    }
    
    public void removeFromCart(Long cartItemId) {
        cartItemRepository.deleteById(cartItemId);
    }
    
    public void updateQuantity(Long cartItemId, Integer quantity) {
        CartItem cartItem = cartItemRepository.findById(cartItemId).orElse(null);
        if (cartItem != null) {
            cartItem.setQuantity(quantity);
            cartItemRepository.save(cartItem);
        }
    }
    
    @Transactional
    public void clearCart(String sessionId) {
        cartItemRepository.deleteBySessionId(sessionId);
        }
    
    public BigDecimal getCartTotal(String sessionId) {
        List<CartItem> cartItems = getCartItems(sessionId);
        return cartItems.stream()
                .map(item -> item.getItemPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
    
    public Integer getCartItemCount(String sessionId) {
        List<CartItem> cartItems = getCartItems(sessionId);
        return cartItems.stream()
                .mapToInt(CartItem::getQuantity)
                .sum();
    }
} 