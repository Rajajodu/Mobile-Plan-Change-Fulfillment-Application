package com.telecom.mobileplan.promotion.controller;

import com.telecom.mobileplan.promotion.dto.PromotionResponseDto;
import com.telecom.mobileplan.promotion.service.PromotionServiceImpl;
import com.telecom.mobileplan.user.entity.User;
import com.telecom.mobileplan.user.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/promotions")
public class PromotionController {

    private final PromotionServiceImpl service;
    private final UserRepository userRepository;

    public PromotionController(PromotionServiceImpl service, UserRepository userRepository) {
        this.service = service;
        this.userRepository = userRepository;
    }

    @GetMapping
    public List<PromotionResponseDto> getPromotions(Authentication authentication) {
        Long userId = null;
        if (authentication != null) {
            String email = authentication.getName();
            User user = userRepository.findByEmail(email).orElse(null);
            if (user != null) userId = user.getId();
        }
        return service.getPromotionsForUser(userId);
    }
}