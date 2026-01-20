package com.telecom.mobileplan.notification.controller;

import org.springframework.web.bind.annotation.*;

import com.telecom.mobileplan.notification.dto.NotificationPreferenceResponseDto;
import com.telecom.mobileplan.notification.dto.NotificationPreferenceUpdateRequestDto;
import com.telecom.mobileplan.notification.service.NotificationPreferenceService;

@RestController
@RequestMapping("/notifications/preferences")
public class NotificationPreferenceController {

    private final NotificationPreferenceService service;

    public NotificationPreferenceController(NotificationPreferenceService service) {
        this.service = service;
    }

    // 🔹 GET preferences
    @GetMapping("/{userId}")
    public NotificationPreferenceResponseDto getPreferences(
            @PathVariable Long userId) {

        return service.getPreferences(userId);
    }

    // 🔹 UPDATE preferences
    @PutMapping("/{userId}")
    public NotificationPreferenceResponseDto updatePreferences(
            @PathVariable Long userId,
            @RequestBody NotificationPreferenceUpdateRequestDto request) {

        return service.updatePreferences(userId, request);
    }
}
