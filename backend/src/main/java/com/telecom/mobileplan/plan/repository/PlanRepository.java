package com.telecom.mobileplan.plan.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.telecom.mobileplan.plan.entity.Plan;

public interface PlanRepository extends JpaRepository<Plan, Long> {

    List<Plan> findByActiveTrue();

    List<Plan> findByCategoryAndActiveTrue(String category);

    List<Plan> findByPriceBetweenAndActiveTrue(double min, double max);

    List<Plan> findByValidityGreaterThanEqualAndActiveTrue(int validity);
}
