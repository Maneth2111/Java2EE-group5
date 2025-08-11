package com.example.demo.repository;

import com.example.demo.model.Sneaker;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.math.BigDecimal;

@Repository
public interface SneakerRepository extends JpaRepository<Sneaker, Long> {
    
    @Query("SELECT s FROM Sneaker s WHERE " +
           "LOWER(s.name) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(s.brand) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(s.description) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(s.colorway) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    List<Sneaker> searchSneakers(@Param("searchTerm") String searchTerm);
    
    List<Sneaker> findByBrandIgnoreCase(String brand);
    
    List<Sneaker> findByCategoryIgnoreCase(String category);
    
    List<Sneaker> findByPriceBetweenOrderByPriceAsc(BigDecimal minPrice, BigDecimal maxPrice);
    
    List<Sneaker> findByReleaseYearOrderByNameAsc(String releaseYear);
} 