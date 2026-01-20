package com.telecom.mobileplan.usage.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "user_usage")
public class Usage {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private Long userId;

    private double dataUsed;   // in GB
    private int voiceUsed;     // in minutes
    private int smsUsed;       // count

    private LocalDateTime lastResetAt;

    public Usage() {}

    @PrePersist
    public void onCreate() {
        this.lastResetAt = LocalDateTime.now();
    }

    // Getters & Setters
    public Long getId() { return id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public double getDataUsed() { return dataUsed; }
    public void setDataUsed(double dataUsed) { this.dataUsed = dataUsed; }

    public int getVoiceUsed() { return voiceUsed; }
    public void setVoiceUsed(int voiceUsed) { this.voiceUsed = voiceUsed; }

    public int getSmsUsed() { return smsUsed; }
    public void setSmsUsed(int smsUsed) { this.smsUsed = smsUsed; }

    public LocalDateTime getLastResetAt() { return lastResetAt; }
    public void setLastResetAt(LocalDateTime lastResetAt) {
        this.lastResetAt = lastResetAt;
    }
}
