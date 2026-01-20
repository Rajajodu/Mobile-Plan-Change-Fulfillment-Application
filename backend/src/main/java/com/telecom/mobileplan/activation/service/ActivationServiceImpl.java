package com.telecom.mobileplan.activation.service;

import com.telecom.mobileplan.notification.service.NotificationService;
import com.telecom.mobileplan.order.entity.Order;
import com.telecom.mobileplan.order.enums.OrderStatus;
import com.telecom.mobileplan.order.repository.OrderRepository;
import com.telecom.mobileplan.plan.entity.Plan;
import com.telecom.mobileplan.planhistory.entity.PlanChangeHistory;
import com.telecom.mobileplan.planhistory.repository.PlanChangeHistoryRepository;
import com.telecom.mobileplan.user.entity.User;
import com.telecom.mobileplan.user.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ActivationServiceImpl implements ActivationService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final PlanChangeHistoryRepository planChangeHistoryRepository;
    private final NotificationService notificationService;

    public ActivationServiceImpl(OrderRepository orderRepository,
                                 UserRepository userRepository,
                                 PlanChangeHistoryRepository planChangeHistoryRepository,
                                 NotificationService notificationService) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.planChangeHistoryRepository = planChangeHistoryRepository;
        this.notificationService = notificationService;
    }

    @Override
    @Transactional
    public void activateOrder(Long orderId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        if (order.getStatus() != OrderStatus.PAID) {
            throw new RuntimeException("Order must be paid before activation");
        }

        User user = order.getUser();
        Plan newPlan = order.getPlan();

        PlanChangeHistory history = new PlanChangeHistory();
        history.setUserId(user.getId());
        history.setOldPlanId(user.getCurrentPlan() != null ? user.getCurrentPlan().getId() : null);
        history.setNewPlanId(newPlan.getId());
        history.setChangedAt(LocalDateTime.now());
        planChangeHistoryRepository.save(history);

        user.setCurrentPlan(newPlan);
        userRepository.save(user);

        order.setStatus(OrderStatus.ACTIVATED);
        order.setActivatedAt(LocalDateTime.now()); // ✅ FIX
        orderRepository.save(order);

        notificationService.sendNotification(
                user.getId(),
                "Plan Activated",
                "Your plan '" + newPlan.getPlanName() + "' has been activated successfully"
        );
    }

}
