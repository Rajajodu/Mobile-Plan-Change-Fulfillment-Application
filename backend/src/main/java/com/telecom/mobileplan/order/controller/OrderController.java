package com.telecom.mobileplan.order.controller;

import com.telecom.mobileplan.order.dto.*;
import com.telecom.mobileplan.order.service.OrderService;
import com.telecom.mobileplan.user.entity.User;
import com.telecom.mobileplan.user.repository.UserRepository;

import org.springframework.security.core.Authentication; // ✅ CORRECT IMPORT
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;
    private final UserRepository userRepository; // ✅ INJECT

    public OrderController(OrderService orderService,
                           UserRepository userRepository) {
        this.orderService = orderService;
        this.userRepository = userRepository;
    }

    // =========================
    // CREATE ORDER (Journey-4)
    // =========================
    @PostMapping
    public OrderResponseDto createOrder(Authentication authentication) {

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return orderService.createOrder(user.getId());
    }

    // =========================
    // ORDER HISTORY (JWT BASED)
    // =========================
    @GetMapping("/history")
    public List<OrderHistoryResponseDto> getOrderHistory(
            Authentication authentication) {

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return orderService.getOrderHistory(user.getId());
    }

    // =========================
    // ORDER HISTORY BY STATUS
    // =========================
    @GetMapping("/history/filter")
    public List<OrderHistoryResponseDto> getOrdersByStatus(
            Authentication authentication,
            @RequestParam String status) {

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return orderService.getOrdersByStatus(user.getId(), status);
    }

    // =========================
    // ORDER STATUS (EPIC 7.1)
    // =========================
    @GetMapping("/{orderId}/status")
    public OrderStatusResponseDto getOrderStatus(
            @PathVariable Long orderId) {

        return orderService.getOrderStatus(orderId);
    }

    // =========================
    // ADVANCED FILTER (JWT BASED)
    // =========================
    @GetMapping("/history/advanced")
    public List<OrderHistoryResponseDto> advancedFilter(
            Authentication authentication,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String orderType,
            @RequestParam(required = false) String paymentMethod,
            @RequestParam(required = false) String fromDate,
            @RequestParam(required = false) String toDate
    ) {

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return orderService.advancedFilter(
                user.getId(), status, orderType, paymentMethod, fromDate, toDate
        );
    }
}
