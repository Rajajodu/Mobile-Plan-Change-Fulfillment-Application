package com.telecom.mobileplan.promotion.service;

import com.telecom.mobileplan.order.enums.OrderStatus;
import com.telecom.mobileplan.order.repository.OrderRepository;
import com.telecom.mobileplan.promotion.entity.Promotion;
import com.telecom.mobileplan.promotion.repository.PromotionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class PromotionCalculatorService {

    private final PromotionRepository promotionRepository;
    private final OrderRepository orderRepository;

    public PromotionCalculatorService(
            PromotionRepository promotionRepository,
            OrderRepository orderRepository) {
        this.promotionRepository = promotionRepository;
        this.orderRepository = orderRepository;
    }

    public double calculateFinalPrice(
            Long userId,
            double basePrice,
            List<String> appliedPromotionsOut) {
    	long successfulOrders = orderRepository.countByUserIdAndStatusIn(
                userId, 
                List.of(OrderStatus.PAID, OrderStatus.ACTIVATED)
        );

        // 1. Check if user is "New"
    	boolean isNewUser = (successfulOrders == 0);

        // 2. Variables to hold the WINNING offers
        double bestPublicDiscount = 0.0;
        String bestPublicTitle = null;

        double bestNewUserDiscount = 0.0;
        String bestNewUserTitle = null;

        // 3. Fetch all active promotions
        List<Promotion> promotions =
                promotionRepository.findByActiveTrueAndValidTillAfter(
                        LocalDate.now().minusDays(1));

        // 4. Loop through and sort them into buckets
        for (Promotion promo : promotions) {
            
            double currentDiscount = 0;
            
            // Calculate value
            if ("FLAT".equalsIgnoreCase(promo.getDiscountType())) {
                currentDiscount = promo.getDiscountValue();
            } else if ("PERCENT".equalsIgnoreCase(promo.getDiscountType())) {
                currentDiscount = (basePrice * promo.getDiscountValue()) / 100;
            }

            // BUCKET A: New User Offers
            if (promo.getTitle().toLowerCase().contains("new")) {
                // Only track this if it's better than the previous best "New User" offer
                if (currentDiscount > bestNewUserDiscount) {
                    bestNewUserDiscount = currentDiscount;
                    bestNewUserTitle = promo.getTitle();
                }
            } 
            // BUCKET B: Public Offers (Festival, Weekend, etc.)
            else {
                // Only track this if it's better than the previous best "Public" offer
                if (currentDiscount > bestPublicDiscount) {
                    bestPublicDiscount = currentDiscount;
                    bestPublicTitle = promo.getTitle();
                }
            }
        }

        // 5. Apply the Best Public Offer (Everyone gets this)
        double totalDiscount = 0;
        
        if (bestPublicTitle != null) {
            totalDiscount += bestPublicDiscount;
            appliedPromotionsOut.add(bestPublicTitle);
        }

        // 6. Apply the Best New User Offer (Only if New User)
        if (isNewUser && bestNewUserTitle != null) {
            totalDiscount += bestNewUserDiscount;
            appliedPromotionsOut.add(bestNewUserTitle);
        }

        // 7. Safety Cap (Price cannot be negative)
        if (totalDiscount > basePrice) {
            totalDiscount = basePrice;
        }

        return basePrice - totalDiscount;
    }
}