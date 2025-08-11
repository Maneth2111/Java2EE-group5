package com.example.demo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "cart_items")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CartItem {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "sneaker_id", nullable = false)
    private Sneaker sneaker;
    
    @Column(nullable = false)
    private Integer quantity;
    
    @Column(length = 10)
    private String selectedSize;
    
    @Column(precision = 10, scale = 2)
    private BigDecimal itemPrice;
    
    @Column(length = 50)
    private String sessionId;
} 