package com.example.demo.service;

import com.example.demo.model.Sneaker;
import com.example.demo.repository.SneakerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SneakerService {
    
    private final SneakerRepository sneakerRepository;
    
    public List<Sneaker> getAllSneakers() {
        return sneakerRepository.findAll();
    }
    
    public Sneaker getSneakerById(Long id) {
        return sneakerRepository.findById(id).orElse(null);
    }
    
    public Sneaker saveSneaker(Sneaker sneaker) {
        return sneakerRepository.save(sneaker);
    }
    
    public Sneaker updateSneaker(Long id, Sneaker updated) {
        return sneakerRepository.findById(id)
                .map(existing -> {
                    existing.setName(updated.getName());
                    existing.setBrand(updated.getBrand());
                    existing.setDescription(updated.getDescription());
                    existing.setPrice(updated.getPrice());
                    existing.setColorway(updated.getColorway());
                    existing.setReleaseYear(updated.getReleaseYear());
                    existing.setCategory(updated.getCategory());
                    existing.setImageUrl(updated.getImageUrl());
                    existing.setCondition(updated.getCondition());
                    existing.setSize(updated.getSize());
                    existing.setStockQuantity(updated.getStockQuantity());
                    existing.setStyleCode(updated.getStyleCode());
                    return sneakerRepository.save(existing);
                })
                .orElse(null);
    }
    
    public void deleteSneaker(Long id) {
        sneakerRepository.deleteById(id);
    }
    
    public List<Sneaker> searchSneakers(String searchTerm) {
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            return getAllSneakers();
        }
        return sneakerRepository.searchSneakers(searchTerm.trim());
    }
    
    public List<Sneaker> getSneakersByBrand(String brand) {
        return sneakerRepository.findByBrandIgnoreCase(brand);
    }
    
    public List<Sneaker> getSneakersByCategory(String category) {
        return sneakerRepository.findByCategoryIgnoreCase(category);
    }
    
    public List<Sneaker> getSneakersByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        return sneakerRepository.findByPriceBetweenOrderByPriceAsc(minPrice, maxPrice);
    }
    
    @PostConstruct
    public void initializeSampleData() {
        // Check if data already exists
        if (sneakerRepository.count() == 0) {
            // Create sample sneakers
            Sneaker sneaker1 = Sneaker.builder()
                    .name("Air Jordan 1 Retro High OG")
                    .brand("Nike")
                    .description("The Air Jordan 1 Retro High OG 'Chicago' features a white leather upper with red overlays and black Swooshes. The classic colorway is completed with a white midsole and red outsole.")
                    .price(new BigDecimal("299.99"))
                    .colorway("White/Red/Black")
                    .releaseYear("2022")
                    .category("Basketball")
                    .imageUrl("https://images.unsplash.com/photo-1549298916-b41d501d3772?w=400")
                    .condition("New")
                    .size("US 10")
                    .stockQuantity(15)
                    .styleCode("555088-101")
                    .build();
            
            Sneaker sneaker2 = Sneaker.builder()
                    .name("Yeezy Boost 350 V2")
                    .brand("Adidas")
                    .description("The Yeezy Boost 350 V2 'Zebra' features a white and black striped Primeknit upper with a translucent white midsole housing full-length Boost technology.")
                    .price(new BigDecimal("399.99"))
                    .colorway("White/Black")
                    .releaseYear("2023")
                    .category("Lifestyle")
                    .imageUrl("https://images.unsplash.com/photo-1606107557195-0e29a4b5b4aa?w=400")
                    .condition("New")
                    .size("US 9")
                    .stockQuantity(8)
                    .styleCode("CP9654")
                    .build();
            
            Sneaker sneaker3 = Sneaker.builder()
                    .name("Air Force 1 '07")
                    .brand("Nike")
                    .description("The Nike Air Force 1 '07 features a clean white leather upper with a classic design. The iconic sneaker includes a white midsole and outsole for a timeless look.")
                    .price(new BigDecimal("129.99"))
                    .colorway("White/White")
                    .releaseYear("2023")
                    .category("Lifestyle")
                    .imageUrl("https://images.unsplash.com/photo-1595950653106-6c9ebd614d3a?w=400")
                    .condition("New")
                    .size("US 11")
                    .stockQuantity(25)
                    .styleCode("CW2288-111")
                    .build();
            
            Sneaker sneaker4 = Sneaker.builder()
                    .name("Ultra Boost 22")
                    .brand("Adidas")
                    .description("The Ultra Boost 22 features a responsive Boost midsole and a Primeknit upper for ultimate comfort and performance during runs.")
                    .price(new BigDecimal("189.99"))
                    .colorway("Black/White")
                    .releaseYear("2022")
                    .category("Running")
                    .imageUrl("https://images.unsplash.com/photo-1608231387042-66d1773070a5?w=400")
                    .condition("New")
                    .size("US 10.5")
                    .stockQuantity(12)
                    .styleCode("GZ0127")
                    .build();
            
            Sneaker sneaker5 = Sneaker.builder()
                    .name("Chuck Taylor All Star")
                    .brand("Converse")
                    .description("The classic Chuck Taylor All Star features a canvas upper with a rubber toe cap and outsole. A timeless design that goes with everything.")
                    .price(new BigDecimal("69.99"))
                    .colorway("Black/White")
                    .releaseYear("2023")
                    .category("Lifestyle")
                    .imageUrl("https://images.unsplash.com/photo-1607522370275-f14206abe5d3?w=400")
                    .condition("New")
                    .size("US 9.5")
                    .stockQuantity(30)
                    .styleCode("162056C")
                    .build();
            
            Sneaker sneaker6 = Sneaker.builder()
                    .name("Air Max 270")
                    .brand("Nike")
                    .description("The Nike Air Max 270 features the brand's tallest Air unit yet for unrivaled, all-day comfort. The breathable mesh upper keeps your feet cool.")
                    .price(new BigDecimal("159.99"))
                    .colorway("White/Blue")
                    .releaseYear("2023")
                    .category("Lifestyle")
                    .imageUrl("https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=400")
                    .condition("New")
                    .size("US 10")
                    .stockQuantity(18)
                    .styleCode("AH8050-100")
                    .build();
            
            Sneaker sneaker7 = Sneaker.builder()
                    .name("Stan Smith")
                    .brand("Adidas")
                    .description("The iconic Stan Smith features a clean leather upper with perforated 3-Stripes and a classic design that has stood the test of time.")
                    .price(new BigDecimal("89.99"))
                    .colorway("White/Green")
                    .releaseYear("2023")
                    .category("Lifestyle")
                    .imageUrl("https://images.unsplash.com/photo-1606107557195-0e29a4b5b4aa?w=400")
                    .condition("New")
                    .size("US 8.5")
                    .stockQuantity(22)
                    .styleCode("M20324")
                    .build();
            
            Sneaker sneaker8 = Sneaker.builder()
                    .name("Old Skool")
                    .brand("Vans")
                    .description("The Vans Old Skool features the iconic side stripe and a durable canvas upper. Perfect for skateboarding and everyday wear.")
                    .price(new BigDecimal("64.99"))
                    .colorway("Black/White")
                    .releaseYear("2023")
                    .category("Skateboarding")
                    .imageUrl("https://images.unsplash.com/photo-1525966222134-fcfa99b8ae77?w=400")
                    .condition("New")
                    .size("US 9")
                    .stockQuantity(20)
                    .styleCode("VN000D3HY28")
                    .build();
            
            Sneaker sneaker9 = Sneaker.builder()
                    .name("Air Jordan 4 Retro")
                    .brand("Nike")
                    .description("The Air Jordan 4 Retro 'Fire Red' features a white leather upper with red accents and a visible Air unit in the heel for cushioning.")
                    .price(new BigDecimal("249.99"))
                    .colorway("White/Red/Black")
                    .releaseYear("2022")
                    .category("Basketball")
                    .imageUrl("https://images.unsplash.com/photo-1556906781-9a412961c28c?w=400")
                    .condition("New")
                    .size("US 10.5")
                    .stockQuantity(10)
                    .styleCode("DH6927-160")
                    .build();
            
            Sneaker sneaker10 = Sneaker.builder()
                    .name("Gazelle")
                    .brand("Adidas")
                    .description("The Adidas Gazelle features a suede upper with the iconic 3-Stripes and a classic design that's perfect for casual wear.")
                    .price(new BigDecimal("79.99"))
                    .colorway("Blue/White")
                    .releaseYear("2023")
                    .category("Lifestyle")
                    .imageUrl("https://images.unsplash.com/photo-1608231387042-66d1773070a5?w=400")
                    .condition("New")
                    .size("US 9.5")
                    .stockQuantity(16)
                    .styleCode("BB5478")
                    .build();
            
            // Save all sneakers
            sneakerRepository.saveAll(List.of(sneaker1, sneaker2, sneaker3, sneaker4, sneaker5, 
                                            sneaker6, sneaker7, sneaker8, sneaker9, sneaker10));
            
            System.out.println("Sample sneaker data initialized successfully!");
        }
    }
} 