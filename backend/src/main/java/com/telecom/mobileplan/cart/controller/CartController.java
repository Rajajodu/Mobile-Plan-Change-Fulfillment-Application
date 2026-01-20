package com.telecom.mobileplan.cart.controller;

import com.telecom.mobileplan.cart.dto.AddToCartRequestDto;
import com.telecom.mobileplan.cart.dto.CartResponseDto;
import com.telecom.mobileplan.cart.repository.CartRepository;
import com.telecom.mobileplan.cart.service.CartService;
import com.telecom.mobileplan.user.entity.User;
import com.telecom.mobileplan.user.repository.UserRepository;

import org.springframework.web.bind.annotation.*;

import java.util.Optional;

import org.springframework.security.core.Authentication;

@RestController
@RequestMapping("/cart")
public class CartController {

    private final CartService service;
    private final UserRepository userRepository; // ✅ ADD THIS

    public CartController(CartService service, UserRepository userRepository) {
        this.service = service;
        this.userRepository = userRepository;
    }

    @PostMapping("/add")
    public CartResponseDto addToCart(@RequestBody AddToCartRequestDto request) {
        return service.addToCart(request);
    }

    // ✅ JWT BASED CART
    @GetMapping
    public CartResponseDto viewMyCart(Authentication authentication) {

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return service.viewCart(user.getId());
    }

    // (optional) later convert this also to JWT
    @DeleteMapping
    public void clearMyCart(Authentication authentication) {

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        service.clearCart(user.getId());
    }
}

