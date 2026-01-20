package com.telecom.mobileplan.user.service;

import com.telecom.mobileplan.order.entity.Order;
import com.telecom.mobileplan.order.enums.OrderStatus;
import com.telecom.mobileplan.order.repository.OrderRepository;
import com.telecom.mobileplan.plan.entity.Plan;
import com.telecom.mobileplan.usage.entity.Usage;
import com.telecom.mobileplan.usage.entity.UsageRepository;
import com.telecom.mobileplan.user.dto.UserPlanStatusResponseDto;
import com.telecom.mobileplan.user.entity.User;
import com.telecom.mobileplan.user.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Optional;

@Service
public class UserStatusServiceImpl implements UserStatusService {

    private final UserRepository userRepository;
    private final OrderRepository orderRepository;
    private final UsageRepository usageRepository;

    public UserStatusServiceImpl(
            UserRepository userRepository,
            OrderRepository orderRepository,
            UsageRepository usageRepository) {

        this.userRepository = userRepository;
        this.orderRepository = orderRepository;
        this.usageRepository = usageRepository;
    }
    
    @Override
    public UserPlanStatusResponseDto getUserPlanStatusByEmail(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return getUserPlanStatus(user.getId());
    }

    @Override
    public UserPlanStatusResponseDto getUserPlanStatus(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        UserPlanStatusResponseDto response = new UserPlanStatusResponseDto();

        // 🔴 NO ACTIVE PLAN CASE
        Optional<Order> optionalOrder =
                orderRepository.findTopByUserIdAndStatusOrderByCreatedAtDesc(
                        userId, OrderStatus.ACTIVATED);

        if (optionalOrder.isEmpty()) {
            response.setHasActivePlan(false);
            response.setMessage("No active plan. Please recharge.");
            return response; // ✅ NO EXCEPTION
        }

        // ✅ ACTIVE PLAN CASE
        Plan plan = user.getCurrentPlan();
        if (plan == null) {
            response.setHasActivePlan(false);
            response.setMessage("No active plan found.");
            return response;
        }

        response.setHasActivePlan(true);
        response.setPlanName(plan.getPlanName());

        Order order = orderRepository
                .findTopByUserIdAndStatusOrderByCreatedAtDesc(
                        userId, OrderStatus.ACTIVATED)
                .orElseThrow(() -> new RuntimeException("Active order not found"));

        LocalDate activationDate = order.getCreatedAt().toLocalDate();
        LocalDate expiryDate = activationDate.plusDays(plan.getValidity());

        response.setActivationDate(activationDate);
        response.setExpiryDate(expiryDate);
        int remainingDays = (int) ChronoUnit.DAYS.between(LocalDate.now(), expiryDate);
        response.setRemainingDays(Math.max(remainingDays, 0));


        Usage usage = usageRepository.findByUserId(userId)
                .orElseGet(() -> {
                    Usage u = new Usage();
                    u.setUserId(userId);
                    return usageRepository.save(u);
                });

        double maxData = plan.getDataPerDay() * plan.getValidity();

        response.setDataUsed(usage.getDataUsed());
        double remainingData = Math.max(maxData - usage.getDataUsed(), 0);
        response.setDataRemaining(remainingData);
        response.setSmsUsed(usage.getSmsUsed());
        response.setVoiceUsed(usage.getVoiceUsed());response.setSmsRemaining(
        	    Math.max(plan.getSmsLimit() - usage.getSmsUsed(), 0)
        		);
        		response.setVoiceRemaining(
        		    Math.max(plan.getVoiceLimit() - usage.getVoiceUsed(), 0)
        		);


        return response;
    }
}