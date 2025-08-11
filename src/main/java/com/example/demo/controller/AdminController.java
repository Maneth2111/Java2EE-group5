package com.example.demo.controller;

import com.example.demo.model.Sneaker;
import com.example.demo.service.CartService;
import com.example.demo.service.SneakerService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin/sneakers")
public class AdminController {

    private final SneakerService sneakerService;
    private final CartService cartService;

    @ModelAttribute
    public void addCartCountToModel(Model model, HttpSession session) {
        String sessionId = session.getId();
        model.addAttribute("cartItemCount", cartService.getCartItemCount(sessionId));
    }

    @GetMapping
    public String listSneakers(Model model) {
        List<Sneaker> sneakers = sneakerService.getAllSneakers();
        model.addAttribute("sneakers", sneakers);
        return "admin";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("sneaker", new Sneaker());
        model.addAttribute("formTitle", "Create Sneaker");
        model.addAttribute("action", "/admin/sneakers");
        return "admin-form";
    }

    @PostMapping
    public String create(@ModelAttribute Sneaker sneaker) {
        sneakerService.saveSneaker(sneaker);
        return "redirect:/admin/sneakers";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        Sneaker sneaker = sneakerService.getSneakerById(id);
        if (sneaker == null) return "redirect:/admin/sneakers";
        model.addAttribute("sneaker", sneaker);
        model.addAttribute("formTitle", "Edit Sneaker");
        model.addAttribute("action", "/admin/sneakers/" + id);
        return "admin-form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id, @ModelAttribute Sneaker sneaker) {
        sneakerService.updateSneaker(id, sneaker);
        return "redirect:/admin/sneakers";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        sneakerService.deleteSneaker(id);
        return "redirect:/admin/sneakers";
    }
}
