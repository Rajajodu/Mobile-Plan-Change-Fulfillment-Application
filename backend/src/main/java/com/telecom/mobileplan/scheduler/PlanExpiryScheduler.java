package com.telecom.mobileplan.scheduler;

import com.telecom.mobileplan.notification.service.NotificationService;
import com.telecom.mobileplan.order.entity.Order;
import com.telecom.mobileplan.order.enums.OrderStatus;
import com.telecom.mobileplan.order.repository.OrderRepository;
import com.telecom.mobileplan.plan.entity.Plan;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;


@Component
public class PlanExpiryScheduler {
	
	
    private final OrderRepository orderRepository;
    private final NotificationService notificationService;

    public PlanExpiryScheduler(
            OrderRepository orderRepository,
            NotificationService notificationService) {
        this.orderRepository = orderRepository;
        this.notificationService = notificationService;
    }

    // ⏰ Runs once every day at 9 AM
    @Transactional
    @Scheduled(cron = "0 0 9 * * ?")
    public void checkPlanExpiry() {
    	System.out.println("🔥 PlanExpiryScheduler running");

        List<Order> activeOrders =
                orderRepository.findByStatus(OrderStatus.ACTIVATED);

        LocalDate today = LocalDate.now();

        for (Order order : activeOrders) {

            Plan plan = order.getPlan();
            LocalDate activationDate = order.getCreatedAt().toLocalDate();
            LocalDate expiryDate =
                    activationDate.plusDays(plan.getValidity());

            long remainingDays =
                    ChronoUnit.DAYS.between(today, expiryDate);

            if (remainingDays == 5 || remainingDays == 3 || remainingDays == 1) {
                notificationService.sendNotification(
                        order.getUser().getId(),
                        "Plan Expiry Alert",
                        "Your plan '" + plan.getPlanName() +
                                "' expires in " + remainingDays + " day(s). Renew now."
                );
            }

            // Optional: expired notification
            if (remainingDays == 0) {
                notificationService.sendNotification(
                        order.getUser().getId(),
                        "Plan Expired",
                        "Your plan '" + plan.getPlanName() +
                                "' has expired. Please renew to continue services."
                );
            }
        }
    }
}
