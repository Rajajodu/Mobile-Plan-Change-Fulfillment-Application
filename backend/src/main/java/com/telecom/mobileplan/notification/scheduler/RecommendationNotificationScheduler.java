package com.telecom.mobileplan.notification.scheduler;

import java.util.List;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.telecom.mobileplan.order.entity.Order;
import com.telecom.mobileplan.order.repository.OrderRepository;
import com.telecom.mobileplan.recommendation.dto.PlanRecommendationResponseDto;
import com.telecom.mobileplan.recommendation.service.RecommendationService;
import com.telecom.mobileplan.notification.service.NotificationService;

@Component
public class RecommendationNotificationScheduler {

    private final OrderRepository orderRepo;
    private final RecommendationService recommendationService;
    private final NotificationService notificationService;

    public RecommendationNotificationScheduler(
            OrderRepository orderRepo,
            RecommendationService recommendationService,
            NotificationService notificationService) {

        this.orderRepo = orderRepo;
        this.recommendationService = recommendationService;
        this.notificationService = notificationService;
    }

    // 🕒 Run once per day (can adjust later)
    @Scheduled(cron = "0 20 9 * * ?")
    public void sendRecommendationNotifications() {
    	System.out.println("🔥 RecommendationScheduler running");

        // Get all users who have at least one order
        List<Order> orders = orderRepo.findAll();

        orders.stream()
              .map(order -> order.getUser().getId())
              .distinct()
              .forEach(this::processUser);
    }

    private void processUser(Long userId) {
        try {
            PlanRecommendationResponseDto recommendation =
                    recommendationService.recommendPlan(userId);

            if (recommendation == null) return;

            notificationService.sendNotification(
                    userId,
                    "Recommended Plan for You",
                    recommendation.getReason()
            );
        } catch (Exception e) {
            // swallow exception to protect scheduler
            System.out.println("⚠ Skipped recommendation for user " + userId);
        }
    }

}
