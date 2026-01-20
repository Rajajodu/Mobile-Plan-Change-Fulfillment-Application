package com.telecom.mobileplan.user.service;

import com.telecom.mobileplan.user.dto.UserProfileResponseDto;
import com.telecom.mobileplan.user.dto.UserProfileUpdateRequestDto;
import com.telecom.mobileplan.user.entity.User;
import com.telecom.mobileplan.user.repository.UserRepository;

import org.springframework.stereotype.Service;

@Service
public class UserProfileServiceImpl implements UserProfileService {

    private final UserRepository userRepository;

    public UserProfileServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // ---------- ID BASED ----------
    @Override
    public UserProfileResponseDto getProfile(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return mapToDto(user);
    }

    @Override
    public UserProfileResponseDto updateProfile(
            Long userId,
            UserProfileUpdateRequestDto request) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setName(request.getName());
        user.setAddress(request.getAddress());
        userRepository.save(user);

        return mapToDto(user);
    }

    // ---------- EMAIL BASED (JWT SAFE) ----------
    @Override
    public UserProfileResponseDto getProfileByEmail(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return mapToDto(user);
    }

    @Override
    public UserProfileResponseDto updateProfileByEmail(
            String email,
            UserProfileUpdateRequestDto request) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setName(request.getName());
        user.setAddress(request.getAddress());
        userRepository.save(user);

        return mapToDto(user);
    }


    private UserProfileResponseDto mapToDto(User user) {

        UserProfileResponseDto dto = new UserProfileResponseDto();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setMobileNumber(user.getMobileNumber());
        dto.setAddress(user.getAddress());
        return dto;
    }
}
