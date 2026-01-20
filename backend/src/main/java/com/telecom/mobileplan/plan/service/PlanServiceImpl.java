package com.telecom.mobileplan.plan.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.telecom.mobileplan.plan.dto.ChangePlanRequestDto;
import com.telecom.mobileplan.plan.dto.PlanCompareRequestDto;
import com.telecom.mobileplan.plan.dto.PlanResponseDto;
import com.telecom.mobileplan.plan.entity.Plan;
import com.telecom.mobileplan.plan.mapper.PlanMapper;
import com.telecom.mobileplan.plan.repository.PlanRepository;
import com.telecom.mobileplan.planhistory.entity.PlanChangeHistory;
import com.telecom.mobileplan.planhistory.repository.PlanChangeHistoryRepository;
import com.telecom.mobileplan.user.entity.User;
import com.telecom.mobileplan.user.repository.UserRepository;

@Service
public class PlanServiceImpl implements PlanService {

    private final UserRepository userRepository;
    private final PlanRepository planRepository;
    private final PlanChangeHistoryRepository historyRepository;

    public PlanServiceImpl(UserRepository userRepository,
                           PlanRepository planRepository,
                           PlanChangeHistoryRepository historyRepository) {
        this.userRepository = userRepository;
        this.planRepository = planRepository;
        this.historyRepository = historyRepository;
    }

    // 🔹 EPIC-2 METHODS (DTO BASED)

    @Override
    public List<PlanResponseDto> getAllActivePlans() {
        return planRepository.findByActiveTrue()
                .stream()
                .map(PlanMapper::toDto)
                .toList();
    }

    @Override
    public List<PlanResponseDto> getPlansByCategory(String category) {
        return planRepository.findByCategoryAndActiveTrue(category)
                .stream()
                .map(PlanMapper::toDto)
                .toList();
    }

    @Override
    public PlanResponseDto getPlanDetails(Long planId) {
        return planRepository.findById(planId)
                .map(PlanMapper::toDto)
                .orElseThrow(() -> new RuntimeException("Plan not found"));
    }

    @Override
    public List<PlanResponseDto> comparePlans(PlanCompareRequestDto request) {
        return planRepository.findAllById(request.getPlanIds())
                .stream()
                .map(PlanMapper::toDto)
                .toList();
    }

    @Override
    public List<PlanResponseDto> filterAndSortPlans(
            String category,
            Double minPrice,
            Double maxPrice,
            Integer minValidity,
            String sortBy) {

        List<Plan> plans = planRepository.findByActiveTrue();

        if (category != null) {
            plans = plans.stream()
                    .filter(p -> p.getCategory().equalsIgnoreCase(category))
                    .toList();
        }

        if (minPrice != null && maxPrice != null) {
            plans = plans.stream()
                    .filter(p -> p.getPrice() >= minPrice && p.getPrice() <= maxPrice)
                    .toList();
        }

        if (minValidity != null) {
            plans = plans.stream()
                    .filter(p -> p.getValidity() >= minValidity)
                    .toList();
        }

        if ("price".equalsIgnoreCase(sortBy)) {
            plans = plans.stream()
                    .sorted((a, b) -> Double.compare(a.getPrice(), b.getPrice()))
                    .toList();
        }

        if ("validity".equalsIgnoreCase(sortBy)) {
            plans = plans.stream()
                    .sorted((a, b) -> Integer.compare(b.getValidity(), a.getValidity()))
                    .toList();
        }

        return plans.stream()
                .map(PlanMapper::toDto)
                .toList();
    }

    // 🔹 EXISTING PLAN CHANGE LOGIC

    @Override
    @Transactional
    public void changePlan(ChangePlanRequestDto request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Plan newPlan = planRepository.findById(request.getNewPlanId())
                .orElseThrow(() -> new RuntimeException("Plan not found"));

        Plan oldPlan = user.getCurrentPlan();

        user.setCurrentPlan(newPlan);
        userRepository.save(user);

        PlanChangeHistory history = new PlanChangeHistory();
        history.setUserId(user.getId());
        history.setOldPlanId(oldPlan != null ? oldPlan.getId() : null);
        history.setNewPlanId(newPlan.getId());
        history.setChangedAt(LocalDateTime.now());

        historyRepository.save(history);
    }
}
