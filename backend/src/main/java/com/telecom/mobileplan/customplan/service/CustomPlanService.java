package com.telecom.mobileplan.customplan.service;

import com.telecom.mobileplan.customplan.dto.CustomPlanPreviewResponseDto;
import com.telecom.mobileplan.customplan.dto.CustomPlanRequestDto;


public interface CustomPlanService {
	CustomPlanPreviewResponseDto preview(CustomPlanRequestDto request);
}
