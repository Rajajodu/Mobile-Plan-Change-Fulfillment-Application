package com.telecom.mobileplan.email;

public interface EmailService {
    void sendOtpEmail(String toEmail, String otp, String purpose);
    void sendOrderConfirmation(String toEmail, String userName, String planName, String amount, String orderId);
}
