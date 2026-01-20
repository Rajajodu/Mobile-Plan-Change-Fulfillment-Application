package com.telecom.mobileplan.promotion.service;

import com.telecom.mobileplan.order.enums.OrderStatus;
import com.telecom.mobileplan.order.repository.OrderRepository;
import com.telecom.mobileplan.promotion.dto.PromotionResponseDto;
import com.telecom.mobileplan.promotion.entity.Promotion;
import com.telecom.mobileplan.promotion.repository.PromotionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class PromotionServiceImpl implements PromotionService {

    private final PromotionRepository repository;
    private final OrderRepository orderRepository;

    public PromotionServiceImpl(
            PromotionRepository repository, 
            OrderRepository orderRepository) {
        this.repository = repository;
        this.orderRepository = orderRepository;
    }

    public List<PromotionResponseDto> getPromotionsForUser(Long userId) {
        
        // Get ALL promotions (including expired ones to show them as "Missed")
        List<Promotion> promotions = repository.findAll(); 

        boolean isNewUser = false;
        if(userId != null) {
             isNewUser = orderRepository.countByUserIdAndStatus(userId, OrderStatus.PAID) == 0;
        }

        List<PromotionResponseDto> response = new ArrayList<>();
        LocalDate today = LocalDate.now();

        for (Promotion p : promotions) {
            if(!p.isActive()) continue; // Skip strictly disabled promos

            PromotionResponseDto dto = new PromotionResponseDto();
            dto.setId(p.getId());
            dto.setTitle(p.getTitle());
            dto.setDescription(p.getDescription());

            if ("FLAT".equals(p.getDiscountType())) {
                dto.setDiscount("₹" + p.getDiscountValue() + " OFF");
            } else {
                dto.setDiscount(p.getDiscountValue() + "% OFF");
            }

            // --- Logic for UI Highlighting ---
            boolean isDateExpired = p.getValidTill().isBefore(today);
            dto.setExpired(isDateExpired);

            boolean isNewUserPromo = p.getTitle().toLowerCase().contains("new");
            
            // It is applicable IF:
            // 1. It is NOT expired AND
            // 2. (It is NOT a new user promo OR The user IS new)
            boolean applicable = !isDateExpired && (!isNewUserPromo || isNewUser);
            
            dto.setApplicable(applicable);

            response.add(dto);
        }
        return response;
    }

    @Override
    public List<PromotionResponseDto> getActivePromotions() {
        // Fallback for non-logged in users
        return getPromotionsForUser(null);
    }
}