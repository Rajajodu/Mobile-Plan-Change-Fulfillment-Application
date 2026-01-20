package com.telecom.mobileplan.notification.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.telecom.mobileplan.notification.dto.NotificationResponseDto;
import com.telecom.mobileplan.notification.entity.Notification;
import com.telecom.mobileplan.notification.repository.NotificationRepository;
import com.telecom.mobileplan.user.entity.User;
import com.telecom.mobileplan.user.repository.UserRepository;
import org.springframework.security.core.Authentication;


@RestController
@RequestMapping("/notifications")
public class NotificationController {

    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;

    public NotificationController(
            NotificationRepository notificationRepository,
            UserRepository userRepository) {
        this.notificationRepository = notificationRepository;
        this.userRepository = userRepository;
    }

    // ✅ GET MY NOTIFICATIONS
    @GetMapping
    public List<NotificationResponseDto> getMyNotifications(
            Authentication authentication) {

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return notificationRepository
                .findByUserIdOrderByCreatedAtDesc(user.getId())
                .stream()
                .map(n -> {
                    NotificationResponseDto dto = new NotificationResponseDto();
                    dto.setId(n.getId());
                    dto.setTitle(n.getTitle());
                    dto.setMessage(n.getMessage());
                    dto.setReadStatus(n.isReadStatus());
                    dto.setCreatedAt(n.getCreatedAt());
                    return dto;
                })
                .toList();
    }

    // ✅ FIX 3: MARK AS READ
    @PutMapping("/read/{id}")
    public void markAsRead(@PathVariable Long id) {

        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification not found"));

        notification.setReadStatus(true);
        notificationRepository.save(notification);
    }
}
