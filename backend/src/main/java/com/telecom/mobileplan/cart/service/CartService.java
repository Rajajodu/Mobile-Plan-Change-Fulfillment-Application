package com.telecom.mobileplan.cart.service;

import com.telecom.mobileplan.cart.dto.AddToCartRequestDto;
import com.telecom.mobileplan.cart.dto.CartResponseDto;
import com.telecom.mobileplan.customplan.dto.ConfirmCustomPlanRequestDto;

public interface CartService {
    CartResponseDto addToCart(AddToCartRequestDto request);
    CartResponseDto viewCart(Long userId);
    void clearCart(Long userId);
    
    CartResponseDto addCustomPlanToCart(ConfirmCustomPlanRequestDto request);

}
