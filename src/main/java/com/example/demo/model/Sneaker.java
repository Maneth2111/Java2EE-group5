package com.example.demo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "sneakers")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Sneaker {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, length = 200)
    private String name;
    
    @Column(nullable = false, length = 100)
    private String brand;
    
    @Column(length = 500)
    private String description;
    
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;
    
    @Column(length = 50)
    private String colorway;
    
    @Column(length = 20)
    private String releaseYear;
    
    @Column(length = 100)
    private String category;
    
    @Column(length = 255)
    private String imageUrl;
    
    @Column(length = 20)
    private String condition;
    
    @Column(length = 10)
    private String size;
    
    @Column(nullable = false)
    private Integer stockQuantity;
    
    @Column(length = 100)
    private String styleCode;
} 