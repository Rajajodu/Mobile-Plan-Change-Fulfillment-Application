package com.telecom.mobileplan.notification.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.telecom.mobileplan.notification.entity.Notification;

public interface NotificationRepository extends JpaRepository<Notification, Long> {

    List<Notification> findByUserIdOrderByCreatedAtDesc(Long userId);
    
    boolean existsByUserIdAndTitle(Long userId, String title);
}
