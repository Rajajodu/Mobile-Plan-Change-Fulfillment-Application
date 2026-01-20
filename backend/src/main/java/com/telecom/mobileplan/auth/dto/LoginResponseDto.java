package com.telecom.mobileplan.auth.dto;

public class LoginResponseDto {

    private String message;
    private Long userId;
    private String token;

    public LoginResponseDto(String message, Long userId, String token) {
        this.message = message;
        this.userId = userId;
        this.token = token;
    }

    public String getMessage() { return message; }
    public Long getUserId() { return userId; }
    public String getToken() { return token; }
}

