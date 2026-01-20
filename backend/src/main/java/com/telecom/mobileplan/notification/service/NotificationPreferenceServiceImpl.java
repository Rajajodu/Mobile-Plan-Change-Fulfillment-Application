package com.telecom.mobileplan.notification.service;

import org.springframework.stereotype.Service;

import com.telecom.mobileplan.notification.dto.NotificationPreferenceResponseDto;
import com.telecom.mobileplan.notification.dto.NotificationPreferenceUpdateRequestDto;
import com.telecom.mobileplan.user.entity.User;
import com.telecom.mobileplan.user.service.UserService;

@Service
public class NotificationPreferenceServiceImpl
        implements NotificationPreferenceService {

    private final UserService userService;

    public NotificationPreferenceServiceImpl(UserService userService) {
        this.userService = userService;
    }

    @Override
    public NotificationPreferenceResponseDto getPreferences(Long userId) {

        User user = userService.findById(userId);
        return mapToDto(user);
    }

    @Override
    public NotificationPreferenceResponseDto updatePreferences(
            Long userId,
            NotificationPreferenceUpdateRequestDto request) {

        User user = userService.findById(userId);

        user.setSmsEnabled(request.isSmsEnabled());
        user.setEmailEnabled(request.isEmailEnabled());
        user.setPushEnabled(request.isPushEnabled());

        userService.save(user);

        return mapToDto(user);
    }

    private NotificationPreferenceResponseDto mapToDto(User user) {

        NotificationPreferenceResponseDto dto =
                new NotificationPreferenceResponseDto();

        dto.setSmsEnabled(user.isSmsEnabled());
        dto.setEmailEnabled(user.isEmailEnabled());
        dto.setPushEnabled(user.isPushEnabled());

        return dto;
    }
}
