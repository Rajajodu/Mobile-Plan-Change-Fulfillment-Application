package com.telecom.mobileplan.user.controller;

import com.telecom.mobileplan.user.dto.UserPlanStatusResponseDto;
import com.telecom.mobileplan.user.service.UserStatusService;
import org.springframework.security.core.Authentication; // ✅ REQUIRED
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserStatusController {

    private final UserStatusService service;

    public UserStatusController(UserStatusService service) {
        this.service = service;
    }

    @GetMapping("/status")
    public UserPlanStatusResponseDto getStatus(Authentication authentication) {
        String email = authentication.getName();
        return service.getUserPlanStatusByEmail(email);
    }
}
