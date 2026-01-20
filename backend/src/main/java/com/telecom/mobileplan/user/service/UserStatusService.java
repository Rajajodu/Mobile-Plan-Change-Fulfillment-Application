package com.telecom.mobileplan.user.service;

import com.telecom.mobileplan.user.dto.UserPlanStatusResponseDto;

public interface UserStatusService {
    UserPlanStatusResponseDto getUserPlanStatus(Long userId);
    UserPlanStatusResponseDto getUserPlanStatusByEmail(String email);
}
