package com.telecom.mobileplan.user.controller;

import com.telecom.mobileplan.user.dto.UserProfileResponseDto;
import com.telecom.mobileplan.user.dto.UserProfileUpdateRequestDto;
import com.telecom.mobileplan.user.service.UserProfileService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/profile")
public class UserProfileController {

    private final UserProfileService service;

    public UserProfileController(UserProfileService service) {
        this.service = service;
    }

    // ✅ GET /profile
    @GetMapping
    public UserProfileResponseDto getProfile(Authentication authentication) {
        String email = authentication.getName(); // ✅ JWT subject
        return service.getProfileByEmail(email);
    }

    // ✅ PUT /profile
    @PutMapping
    public UserProfileResponseDto updateProfile(
            Authentication authentication,
            @RequestBody UserProfileUpdateRequestDto request) {

        String email = authentication.getName();
        return service.updateProfileByEmail(email, request);
    }
}
