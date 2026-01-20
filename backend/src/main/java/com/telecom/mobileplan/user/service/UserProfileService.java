package com.telecom.mobileplan.user.service;

import com.telecom.mobileplan.user.dto.UserProfileResponseDto;
import com.telecom.mobileplan.user.dto.UserProfileUpdateRequestDto;

public interface UserProfileService {

    UserProfileResponseDto getProfile(Long userId);

    UserProfileResponseDto updateProfile(Long userId,
                                         UserProfileUpdateRequestDto request);
    
    UserProfileResponseDto getProfileByEmail(String email);

    UserProfileResponseDto updateProfileByEmail(
            String email,
            UserProfileUpdateRequestDto request
    );
}
