package com.telecom.mobileplan.auth.service;

import com.telecom.mobileplan.auth.dto.*;

public interface AuthService {

    String register(RegisterRequestDto request);

    String verifyOtp(String email, String otp);

    LoginResponseDto login(LoginRequestDto request);

    String forgotPassword(String email);

    String verifyForgotOtp(VerifyForgotOtpRequestDto request);

    String resetPassword(ResetPasswordRequestDto request);

    String resendOtp(String email);
}
