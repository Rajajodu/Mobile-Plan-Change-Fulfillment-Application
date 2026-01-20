package com.telecom.mobileplan.auth.service;

import com.telecom.mobileplan.auth.dto.*;
import com.telecom.mobileplan.email.EmailService;
import com.telecom.mobileplan.otp.entity.OtpVerification;
import com.telecom.mobileplan.otp.repository.OtpVerificationRepository;
import com.telecom.mobileplan.security.JwtUtil;
import com.telecom.mobileplan.user.entity.User;
import com.telecom.mobileplan.user.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final OtpVerificationRepository otpRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;
    private final JwtUtil jwtUtil;

    public AuthServiceImpl(UserRepository userRepository,
                           OtpVerificationRepository otpRepository,
                           PasswordEncoder passwordEncoder,
                           EmailService emailService,
                           JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.otpRepository = otpRepository;
        this.passwordEncoder = passwordEncoder;
        this.emailService = emailService;
        this.jwtUtil = jwtUtil;
    }

    /* ---------------- OTP GENERATOR ---------------- */
    private String generateOtp() {
        return String.valueOf(100000 + new Random().nextInt(900000));
    }

    /* ---------------- REGISTER ---------------- */
    @Override
    public String register(RegisterRequestDto request) {

        if (userRepository
                .findByEmailOrMobileNumber(
                        request.getEmail(),
                        request.getMobileNumber())
                .isPresent()) {
            throw new RuntimeException("User already exists");
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setMobileNumber(request.getMobileNumber());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setActive(false);

        userRepository.save(user);

        return resendOtp(request.getEmail());
    }

    /* ---------------- VERIFY REGISTER OTP ---------------- */
    @Override
    public String verifyOtp(String email, String otp) {

        OtpVerification otpEntity = otpRepository
                .findTopByEmailOrderByIdDesc(email)
                .orElseThrow(() -> new RuntimeException("OTP not found"));

        if (!"REGISTER".equals(otpEntity.getPurpose()))
            throw new RuntimeException("Invalid OTP purpose");

        if (otpEntity.isVerified())
            throw new RuntimeException("OTP already verified");

        if (otpEntity.getExpiryTime().isBefore(LocalDateTime.now()))
            throw new RuntimeException("OTP expired");

        if (!otpEntity.getOtp().equals(otp))
            throw new RuntimeException("Invalid OTP");

        otpEntity.setVerified(true);
        otpRepository.save(otpEntity);

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setActive(true);
        userRepository.save(user);

        return "User verified successfully";
    }

    /* ---------------- LOGIN ---------------- */
    @Override
    public LoginResponseDto login(LoginRequestDto request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        if (!user.isActive()) {
            throw new RuntimeException("User not verified");
        }

        // ✅ FIX: correct JWT generation
        String token = jwtUtil.generateToken(
                user.getEmail(),
                user.getId()
        );

        return new LoginResponseDto(
                "Login successful",
                user.getId(),
                token
        );
    }

    /* ---------------- FORGOT PASSWORD ---------------- */
    @Override
    public String forgotPassword(String email) {

        userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        String otp = generateOtp();

        OtpVerification otpEntity = new OtpVerification();
        otpEntity.setEmail(email);
        otpEntity.setOtp(otp);
        otpEntity.setPurpose("FORGOT");
        otpEntity.setExpiryTime(LocalDateTime.now().plusMinutes(5));
        otpEntity.setVerified(false);

        otpRepository.save(otpEntity);
        emailService.sendOtpEmail(email, otp, "Password Reset");

        return "OTP sent to email";
    }

    /* ---------------- VERIFY FORGOT OTP ---------------- */
    @Override
    public String verifyForgotOtp(VerifyForgotOtpRequestDto request) {

        OtpVerification otpEntity = otpRepository
                .findTopByEmailOrderByIdDesc(request.getEmail())
                .orElseThrow(() -> new RuntimeException("OTP not found"));

        if (!"FORGOT".equals(otpEntity.getPurpose()))
            throw new RuntimeException("Invalid OTP purpose");

        if (otpEntity.isVerified())
            throw new RuntimeException("OTP already verified");

        if (otpEntity.getExpiryTime().isBefore(LocalDateTime.now()))
            throw new RuntimeException("OTP expired");

        if (!otpEntity.getOtp().equals(request.getOtp()))
            throw new RuntimeException("Invalid OTP");

        otpEntity.setVerified(true);
        otpRepository.save(otpEntity);

        return "OTP verified";
    }

    /* ---------------- RESET PASSWORD ---------------- */
    @Override
    public String resetPassword(ResetPasswordRequestDto request) {

        OtpVerification otp = otpRepository
                .findTopByEmailOrderByIdDesc(request.getEmail())
                .orElseThrow(() -> new RuntimeException("OTP not found"));

        if (!otp.isVerified() || !"FORGOT".equals(otp.getPurpose())) {
            throw new RuntimeException("OTP not verified");
        }

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        if (passwordEncoder.matches(request.getNewPassword(), user.getPassword())) {
            throw new RuntimeException("New password cannot be the same as your old password.");
        }

        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);

        return "Password reset successful";
    }

    /* ---------------- RESEND OTP (REGISTER ONLY) ---------------- */
    @Override
    public String resendOtp(String email) {

        String otp = generateOtp();

        OtpVerification otpEntity = new OtpVerification();
        otpEntity.setEmail(email);
        otpEntity.setOtp(otp);
        otpEntity.setPurpose("REGISTER");
        otpEntity.setExpiryTime(LocalDateTime.now().plusMinutes(5));
        otpEntity.setVerified(false);

        otpRepository.save(otpEntity);
        emailService.sendOtpEmail(email, otp, "Registration");

        return "OTP sent successfully";
    }
}
