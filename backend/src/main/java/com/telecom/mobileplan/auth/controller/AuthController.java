package com.telecom.mobileplan.auth.controller;

import com.telecom.mobileplan.auth.dto.*;
import com.telecom.mobileplan.auth.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // ✅ REGISTER
    @PostMapping("/register")
    public String register(@RequestBody RegisterRequestDto request) {
        return authService.register(request);
    }

    // ✅ VERIFY REGISTER OTP
    @PostMapping("/verify-otp")
    public String verifyOtp(
            @RequestParam String email,
            @RequestParam String otp
    ) {
        return authService.verifyOtp(email, otp);
    }

    // ✅ LOGIN (NO CHANGE IN DTO)
    @PostMapping("/login")
    public LoginResponseDto login(@RequestBody LoginRequestDto request) {
        return authService.login(request);
    }

    // ✅ FORGOT PASSWORD (SEND OTP)
    @PostMapping("/forgot-password")
    public String forgotPassword(@RequestBody ForgotPasswordRequestDto request) {
        return authService.forgotPassword(request.getEmail());
    }

    // ✅ VERIFY FORGOT PASSWORD OTP
    @PostMapping("/verify-forgot-otp")
    public String verifyForgotOtp(@RequestBody VerifyForgotOtpRequestDto request) {
        return authService.verifyForgotOtp(request);
    }


    // ✅ RESET PASSWORD
    @PostMapping("/reset-password")
    public String resetPassword(@RequestBody ResetPasswordRequestDto request) {
        return authService.resetPassword(request);
    }



    // ✅ RESEND OTP
    @PostMapping("/resend-otp")
    public String resendOtp(@RequestBody ForgotPasswordRequestDto request) {
        return authService.resendOtp(request.getEmail());
    }
}
