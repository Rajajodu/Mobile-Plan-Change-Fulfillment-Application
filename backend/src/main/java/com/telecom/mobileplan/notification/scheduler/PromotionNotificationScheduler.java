package com.telecom.mobileplan.notification.scheduler;

import java.time.LocalDate;
import java.util.List;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.telecom.mobileplan.notification.service.NotificationService;
import com.telecom.mobileplan.promotion.entity.Promotion;
import com.telecom.mobileplan.promotion.repository.PromotionRepository;
import com.telecom.mobileplan.user.entity.User;
import com.telecom.mobileplan.user.repository.UserRepository;

@Component
public class PromotionNotificationScheduler {

    private final PromotionRepository promotionRepo;
    private final UserRepository userRepo;
    private final NotificationService notificationService;

    public PromotionNotificationScheduler(
            PromotionRepository promotionRepo,
            UserRepository userRepo,
            NotificationService notificationService) {

        this.promotionRepo = promotionRepo;
        this.userRepo = userRepo;
        this.notificationService = notificationService;
    }

    // 🕒 Run once per day (change to every minute for testing)
    @Scheduled(cron = "0 10 9 * * ?")
    public void notifyActivePromotions() {
    	System.out.println("🔥 PromotionScheduler running");

        List<Promotion> promotions =
                promotionRepo.findByActiveTrueAndValidTillAfter(LocalDate.now());

        if (promotions.isEmpty()) {
            return;
        }

        List<User> users = userRepo.findAll();

        for (Promotion promo : promotions) {

            String title = "🔥 Promotion: " + promo.getTitle();

            String message = promo.getDescription()
                    + " | "
                    + (promo.getDiscountType().equalsIgnoreCase("FLAT")
                        ? "₹" + promo.getDiscountValue() + " OFF"
                        : promo.getDiscountValue() + "% OFF");

            for (User user : users) {
                notificationService.sendNotification(
                        user.getId(),
                        title,
                        message
                );
            }
        }
    }
}
