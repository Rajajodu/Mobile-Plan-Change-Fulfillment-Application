package com.telecom.mobileplan.customplan.controller;

import org.springframework.web.bind.annotation.*;

import com.telecom.mobileplan.cart.dto.CartResponseDto;
import com.telecom.mobileplan.cart.service.CartService;
import com.telecom.mobileplan.customplan.dto.ConfirmCustomPlanRequestDto;
import com.telecom.mobileplan.customplan.dto.CustomPlanPreviewResponseDto;
import com.telecom.mobileplan.customplan.dto.CustomPlanRequestDto;
import com.telecom.mobileplan.customplan.service.CustomPlanService;

@RestController
@RequestMapping("/custom-plans")
public class CustomPlanController {

    private final CustomPlanService customPlanService;
    private final CartService cartService;

    public CustomPlanController(
            CustomPlanService customPlanService,
            CartService cartService) {
        this.customPlanService = customPlanService;
        this.cartService = cartService;
    }

    // ✅ PREVIEW
    @PostMapping("/preview")
    public CustomPlanPreviewResponseDto preview(
            @RequestBody CustomPlanRequestDto request) {
        return customPlanService.preview(request);
    }

    // ✅ CONFIRM → ADD TO CART
    @PostMapping("/confirm")
    public CartResponseDto confirmCustomPlan(
            @RequestBody ConfirmCustomPlanRequestDto request) {
        return cartService.addCustomPlanToCart(request);
    }
}
