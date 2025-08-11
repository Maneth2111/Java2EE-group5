package com.example.demo.controller;

import com.example.demo.model.CartItem;
import com.example.demo.model.Sneaker;
import com.example.demo.service.CartService;
import com.example.demo.service.SneakerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class HomeController {

    private final SneakerService sneakerService;
    private final CartService cartService;
    
    @ModelAttribute
    public void addCartCountToModel(Model model, HttpSession session) {
        String sessionId = session.getId();
        model.addAttribute("cartItemCount", cartService.getCartItemCount(sessionId));
    }

    @GetMapping("/")
    public String home(Model model, HttpSession session) {
        List<Sneaker> sneakers = sneakerService.getAllSneakers();
        
        model.addAttribute("sneakers", sneakers);
        return "home";
    }
    
    @GetMapping("/search")
    public String search(@RequestParam(required = false) String q, Model model, HttpSession session) {
        List<Sneaker> sneakers = sneakerService.searchSneakers(q);
        
        model.addAttribute("sneakers", sneakers);
        model.addAttribute("searchTerm", q);
        return "home";
    }
    
    @GetMapping("/sneaker/{id}")
    public String sneakerDetail(@PathVariable Long id, Model model, HttpSession session) {
        Sneaker sneaker = sneakerService.getSneakerById(id);
        if (sneaker == null) return "redirect:/";
        
        model.addAttribute("sneaker", sneaker);
        return "sneaker-detail";
    }
    
    @GetMapping("/cart")
    public String cart(Model model, HttpSession session) {
        String sessionId = session.getId();
        List<CartItem> cartItems = cartService.getCartItems(sessionId);
        
        model.addAttribute("cartItems", cartItems);
        model.addAttribute("cartTotal", cartService.getCartTotal(sessionId));
        return "cart";
    }
    
    @PostMapping("/cart/add")
    @ResponseBody
    public String addToCart(@RequestParam Long sneakerId, @RequestParam Integer quantity, @RequestParam String size, HttpSession session) {
        try {
            String sessionId = session.getId();
            cartService.addToCart(sneakerId, sessionId, quantity, size);
            return "success";
        } catch (Exception e) {
            return "error: " + e.getMessage();
        }
    }
    
    @PostMapping("/cart/remove")
    @ResponseBody
    public String removeFromCart(@RequestParam Long cartItemId) {
        try {
            cartService.removeFromCart(cartItemId);
            return "success";
        } catch (Exception e) {
            return "error: " + e.getMessage();
        }
    }
    
    @PostMapping("/cart/update")
    @ResponseBody
    public String updateQuantity(@RequestParam Long cartItemId, @RequestParam Integer quantity) {
        try {
            cartService.updateQuantity(cartItemId, quantity);
            return "success";
        } catch (Exception e) {
            return "error: " + e.getMessage();
        }
    }
    
    @GetMapping("/about")
    public String about(Model model, HttpSession session) {
        return "about";
    }
    
    @GetMapping("/cart/count")
    @ResponseBody
    public String getCartCount(HttpSession session) {
        String sessionId = session.getId();
        return String.valueOf(cartService.getCartItemCount(sessionId));
    }
    
    @PostMapping("/cart/clear")
    @ResponseBody
    public String clearCart(HttpSession session) {
        try {
            String sessionId = session.getId();
            cartService.clearCart(sessionId);
            return "success";
        } catch (Exception e) {
            return "error: " + e.getMessage();
        }
    }
}
