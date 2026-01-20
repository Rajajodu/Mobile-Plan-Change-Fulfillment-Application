package com.telecom.mobileplan.cart.service;

import com.telecom.mobileplan.cart.dto.AddToCartRequestDto;
import com.telecom.mobileplan.cart.dto.CartResponseDto;
import com.telecom.mobileplan.cart.entity.Cart;
import com.telecom.mobileplan.cart.repository.CartRepository;
import com.telecom.mobileplan.customplan.dto.ConfirmCustomPlanRequestDto;
import com.telecom.mobileplan.plan.entity.Plan;
import com.telecom.mobileplan.plan.repository.PlanRepository;
import com.telecom.mobileplan.promotion.service.PromotionCalculatorService; 
import com.telecom.mobileplan.user.entity.User;
import com.telecom.mobileplan.user.repository.UserRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepo;
    private final UserRepository userRepo;
    private final PlanRepository planRepo;
    private final PromotionCalculatorService promoCalculator; 

    public CartServiceImpl(
            CartRepository cartRepo,
            UserRepository userRepo,
            PlanRepository planRepo,
            PromotionCalculatorService promoCalculator) { 

        this.cartRepo = cartRepo;
        this.userRepo = userRepo;
        this.planRepo = planRepo;
        this.promoCalculator = promoCalculator;
    }

    @Override
    public CartResponseDto addToCart(AddToCartRequestDto request) {

        User user = userRepo.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Plan plan = planRepo.findById(request.getPlanId())
                .orElseThrow(() -> new RuntimeException("Plan not found"));

        if (!plan.isActive()) {
            throw new RuntimeException("Plan is not active");
        }
        
        // Remove old cart if exists (Single item cart logic)
        cartRepo.findByUser(user).ifPresent(cartRepo::delete);

        Cart cart = new Cart();
        cart.setUser(user);
        cart.setPlan(plan);

        // --- PROMOTION CALCULATION START ---
        List<String> appliedPromos = new ArrayList<>();
        double finalPrice = promoCalculator.calculateFinalPrice(
                user.getId(), 
                plan.getPrice(), 
                appliedPromos
        );
        // -----------------------------------

        cart.setBasePrice(plan.getPrice());
        cart.setFinalPrice(finalPrice);
        cart.setDiscount(plan.getPrice() - finalPrice);
        
        // Save applied promo names for reference
        if (!appliedPromos.isEmpty()) {
            cart.setCustomizationDetails("Promos: " + String.join(", ", appliedPromos));
        }

        cartRepo.save(cart);
        return buildResponse(cart);
    }
    
    @Override
    public CartResponseDto viewCart(Long userId) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Optional<Cart> cartOpt = cartRepo.findByUser(user);
        if (cartOpt.isEmpty()) {
            return new CartResponseDto(); // Return empty DTO or handle as needed
        }
        return buildResponse(cartOpt.get());
    }

    @Override
    public void clearCart(Long userId) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        cartRepo.findByUser(user).ifPresent(cartRepo::delete);
    }
    
    @Override
    public CartResponseDto addCustomPlanToCart(ConfirmCustomPlanRequestDto request) {
        User user = userRepo.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Plan plan = planRepo.findById(request.getBasePlanId())
                .orElseThrow(() -> new RuntimeException("Plan not found"));

        // Remove old cart
        cartRepo.findByUser(user).ifPresent(cartRepo::delete);

        // 1. Calculate Base Custom Price
        double baseCustomPrice = plan.getPrice()
                + (request.getExtraDataGb() * 20)
                + (request.getExtraSms() * 1)
                + (request.isInternationalRoaming() ? 149 : 0);

        // 2. Apply Promotions to that Custom Price
        List<String> appliedPromos = new ArrayList<>();
        double finalPrice = promoCalculator.calculateFinalPrice(
                user.getId(), 
                baseCustomPrice, 
                appliedPromos
        );

        Cart cart = new Cart();
        cart.setUser(user);
        cart.setPlan(plan);
        cart.setBasePrice(baseCustomPrice); // Base is the custom total
        cart.setFinalPrice(finalPrice);
        cart.setDiscount(baseCustomPrice - finalPrice);
        cart.setCustomPlan(true);

        String details = "ExtraData=" + request.getExtraDataGb() +
                ", ExtraSMS=" + request.getExtraSms() +
                ", Roaming=" + request.isInternationalRoaming();
        
        if (!appliedPromos.isEmpty()) {
            details += " | Promos: " + String.join(", ", appliedPromos);
        }
        cart.setCustomizationDetails(details);

        cartRepo.save(cart);
        return buildResponse(cart);
    }

    private CartResponseDto buildResponse(Cart cart) {
        CartResponseDto dto = new CartResponseDto();
        dto.setPlanName(cart.getPlan().getPlanName());
        dto.setBasePrice(cart.getBasePrice());
        dto.setDiscount(cart.getDiscount());
        dto.setFinalPrice(cart.getFinalPrice());
        return dto;
    }
}