package com.telecom.mobileplan.usage.controller;

import com.telecom.mobileplan.usage.dto.UpdateUsageRequestDto;
import com.telecom.mobileplan.usage.dto.UsageResponseDto;
import com.telecom.mobileplan.usage.service.UsageService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usage")
public class UsageController {

    private final UsageService usageService;

    public UsageController(UsageService usageService) {
        this.usageService = usageService;
    }

    @GetMapping("/{userId}")
    public UsageResponseDto getUsage(@PathVariable Long userId) {
        return usageService.getUsage(userId);
    }

    @PostMapping("/update")
    public void updateUsage(@RequestBody UpdateUsageRequestDto request) {
        usageService.updateUsage(request);
    }

    @PostMapping("/reset/{userId}")
    public void resetUsage(@PathVariable Long userId) {
        usageService.resetUsage(userId);
    }
}
