package com.telecom.mobileplan.faq.repository;

import com.telecom.mobileplan.faq.entity.Faq;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FaqRepository extends JpaRepository<Faq, Long> {

    List<Faq> findByCategoryIgnoreCase(String category);
}
