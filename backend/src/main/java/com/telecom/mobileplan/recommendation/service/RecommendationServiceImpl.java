package com.telecom.mobileplan.recommendation.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.telecom.mobileplan.order.entity.Order;
import com.telecom.mobileplan.order.repository.OrderRepository;
import com.telecom.mobileplan.plan.entity.Plan;
import com.telecom.mobileplan.plan.repository.PlanRepository;
import com.telecom.mobileplan.recommendation.dto.PlanRecommendationResponseDto;

@Service
public class RecommendationServiceImpl implements RecommendationService {

    private final OrderRepository orderRepo;
    private final PlanRepository planRepo;

    public RecommendationServiceImpl(OrderRepository orderRepo,
                                     PlanRepository planRepo) {
        this.orderRepo = orderRepo;
        this.planRepo = planRepo;
    }

    @Override
    public PlanRecommendationResponseDto recommendPlan(Long userId) {

        List<Order> orders =
                orderRepo.findByUserIdOrderByCreatedAtDesc(userId);

        PlanRecommendationResponseDto response =
                new PlanRecommendationResponseDto();

        // 🔹 No history → default plan
        if (orders.isEmpty()) {
            response.setRecommendedPlan("Standard 299");
            response.setReason("Popular starter plan for new users");
            return response;
        }

        Order latestOrder = orders.get(0);

        // 🔹 Rule 1: Custom plan user
        if (latestOrder.isCustomPlan()) {
            response.setRecommendedPlan("Custom Flex Plan");
            response.setReason(
                "You frequently customize your plan. A flexible plan suits your usage."
            );
            return response;
        }

        // 🔹 Rule 2: High spender
        if (latestOrder.getFinalPrice() > 500) {
            response.setRecommendedPlan("Premium 599");
            response.setReason(
                "Your recent usage indicates high consumption. Premium plans give better value."
            );
            return response;
        }

        // 🔹 Rule 3: Low spender
        if (latestOrder.getFinalPrice() < 300) {
            response.setRecommendedPlan("Saver 199");
            response.setReason(
                "Your usage is minimal. A budget plan will reduce costs."
            );
            return response;
        }

        // 🔹 Fallback
        response.setRecommendedPlan("Standard 399");
        response.setReason("Balanced plan based on your recent usage");

        return response;
    }
}
