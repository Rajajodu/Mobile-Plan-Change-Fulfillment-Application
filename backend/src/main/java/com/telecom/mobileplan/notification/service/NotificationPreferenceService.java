package com.telecom.mobileplan.notification.service;

import com.telecom.mobileplan.notification.dto.NotificationPreferenceResponseDto;
import com.telecom.mobileplan.notification.dto.NotificationPreferenceUpdateRequestDto;

public interface NotificationPreferenceService {

    NotificationPreferenceResponseDto getPreferences(Long userId);

    NotificationPreferenceResponseDto updatePreferences(
            Long userId,
            NotificationPreferenceUpdateRequestDto request
    );
}
