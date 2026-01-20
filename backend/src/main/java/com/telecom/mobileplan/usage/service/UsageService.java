package com.telecom.mobileplan.usage.service;

import com.telecom.mobileplan.usage.dto.UpdateUsageRequestDto;
import com.telecom.mobileplan.usage.dto.UsageResponseDto;

public interface UsageService {

    UsageResponseDto getUsage(Long userId);

    void updateUsage(UpdateUsageRequestDto request);

    void resetUsage(Long userId);
}
