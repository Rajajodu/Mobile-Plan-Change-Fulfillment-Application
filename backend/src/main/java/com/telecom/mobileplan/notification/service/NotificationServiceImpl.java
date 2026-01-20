package com.telecom.mobileplan.notification.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.telecom.mobileplan.notification.entity.Notification;
import com.telecom.mobileplan.notification.repository.NotificationRepository;
import com.telecom.mobileplan.user.entity.User;
import com.telecom.mobileplan.user.service.UserService;

@Service
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final UserService userService;   // ✅ inject service

    public NotificationServiceImpl(NotificationRepository notificationRepository,
                                   UserService userService) {
        this.notificationRepository = notificationRepository;
        this.userService = userService;
    }

    @Override
    public void sendNotification(Long userId, String title, String message) {

        // ✅ correct service call
        User user = userService.findById(userId);

        // 🔹 Respect PUSH preference
        if (!user.isPushEnabled()) {
            return; // 🚫 user opted out
        }
        
        if (notificationRepository.existsByUserIdAndTitle(userId, title)) {
            return ; // 🚫 already sent
        }

        Notification notification = new Notification();
        notification.setUserId(userId);
        notification.setTitle(title);
        notification.setMessage(message);
        notification.setReadStatus(false);
        notification.setCreatedAt(LocalDateTime.now());

        notificationRepository.save(notification);
    }
}
