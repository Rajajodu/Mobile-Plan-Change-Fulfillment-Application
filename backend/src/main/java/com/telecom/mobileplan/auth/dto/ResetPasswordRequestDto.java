package com.telecom.mobileplan.auth.dto;

public class ResetPasswordRequestDto {

    private String email;          // ✅ ADD THIS
    private String newPassword;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }


    public String getNewPassword() {
        return newPassword;
    }

    public void setNewPassword(String newPassword) {
        this.newPassword = newPassword;
    }
}
