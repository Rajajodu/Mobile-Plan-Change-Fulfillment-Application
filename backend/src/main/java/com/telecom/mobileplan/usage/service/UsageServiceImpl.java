package com.telecom.mobileplan.usage.service;

import com.telecom.mobileplan.notification.service.NotificationService;
import com.telecom.mobileplan.plan.entity.Plan;
import com.telecom.mobileplan.usage.dto.UpdateUsageRequestDto;
import com.telecom.mobileplan.usage.dto.UsageResponseDto;
import com.telecom.mobileplan.usage.entity.Usage;
import com.telecom.mobileplan.usage.entity.UsageRepository;
import com.telecom.mobileplan.user.entity.User;
import com.telecom.mobileplan.user.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UsageServiceImpl implements UsageService {

    // 🔹 Fields (ONLY here)
    private final UsageRepository usageRepository;
    private final UserRepository userRepository;
    private final NotificationService notificationService;

    // 🔹 ONE valid constructor (ONLY one)
    public UsageServiceImpl(
            UsageRepository usageRepository,
            UserRepository userRepository,
            NotificationService notificationService) {

        this.usageRepository = usageRepository;
        this.userRepository = userRepository;
        this.notificationService = notificationService;
    }

    // 🔹 Get usage
    @Override
    public UsageResponseDto getUsage(Long userId) {

        Usage usage = usageRepository.findByUserId(userId)
                .orElseGet(() -> {
                    Usage u = new Usage();
                    u.setUserId(userId);
                    return usageRepository.save(u);
                });

        UsageResponseDto dto = new UsageResponseDto();
        dto.setDataUsed(usage.getDataUsed());
        dto.setVoiceUsed(usage.getVoiceUsed());
        dto.setSmsUsed(usage.getSmsUsed());
        dto.setLastResetAt(usage.getLastResetAt());

        return dto;
    }

    // 🔹 Update usage with validation
    @Override
    public void updateUsage(UpdateUsageRequestDto request) {

        Usage usage = usageRepository.findByUserId(request.getUserId())
                .orElseThrow(() -> new RuntimeException("Usage record not found"));

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Plan plan = user.getCurrentPlan();
        if (plan == null) {
            throw new RuntimeException("No active plan for user");
        }

        double maxData = plan.getDataPerDay() * plan.getValidity();

        if (usage.getDataUsed() + request.getDataUsed() > maxData) {
            throw new RuntimeException("Data usage limit exceeded");
        }

        if (usage.getVoiceUsed() + request.getVoiceUsed() > plan.getVoiceLimit()) {
            throw new RuntimeException("Voice usage limit exceeded");
        }

        if (usage.getSmsUsed() + request.getSmsUsed() > plan.getSmsLimit()) {
            throw new RuntimeException("SMS usage limit exceeded");
        }

        usage.setDataUsed(usage.getDataUsed() + request.getDataUsed());
        usage.setVoiceUsed(usage.getVoiceUsed() + request.getVoiceUsed());
        usage.setSmsUsed(usage.getSmsUsed() + request.getSmsUsed());

        usageRepository.save(usage);

        checkUsageThresholds(user, usage, plan);
    }

    // 🔹 Reset usage
    @Override
    public void resetUsage(Long userId) {

        Usage usage = usageRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Usage record not found"));

        usage.setDataUsed(0);
        usage.setVoiceUsed(0);
        usage.setSmsUsed(0);
        usage.setLastResetAt(LocalDateTime.now());

        usageRepository.save(usage);
    }

    // 🔹 Alerts
    private void checkUsageThresholds(User user, Usage usage, Plan plan) {

        double maxData = plan.getDataPerDay() * plan.getValidity();
        double dataPercent = (usage.getDataUsed() / maxData) * 100;

        if (dataPercent >= 100) {
            notificationService.sendNotification(
                    user.getId(),
                    "Data Limit Reached",
                    "You have exhausted your data limit"
            );
        } else if (dataPercent >= 80) {
            notificationService.sendNotification(
                    user.getId(),
                    "Data Usage Alert",
                    "You have used 80% of your data limit"
            );
        }

        if (usage.getVoiceUsed() >= plan.getVoiceLimit()) {
            notificationService.sendNotification(
                    user.getId(),
                    "Voice Limit Reached",
                    "You have exhausted your voice call limit"
            );
        }

        if (usage.getSmsUsed() >= plan.getSmsLimit()) {
            notificationService.sendNotification(
                    user.getId(),
                    "SMS Limit Reached",
                    "You have exhausted your SMS limit"
            );
        }
    }
}