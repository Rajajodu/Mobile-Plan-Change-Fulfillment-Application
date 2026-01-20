package com.telecom.mobileplan.promotion.repository;

import com.telecom.mobileplan.promotion.entity.Promotion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface PromotionRepository extends JpaRepository<Promotion, Long> {

    List<Promotion> findByActiveTrueAndValidTillAfter(LocalDate date);
    
    
}
