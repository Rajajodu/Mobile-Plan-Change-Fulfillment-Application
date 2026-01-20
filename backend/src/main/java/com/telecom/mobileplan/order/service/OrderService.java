package com.telecom.mobileplan.order.service;

import com.telecom.mobileplan.order.dto.CreateOrderRequestDto;
import com.telecom.mobileplan.order.dto.OrderHistoryResponseDto;
import com.telecom.mobileplan.order.dto.OrderResponseDto;
import com.telecom.mobileplan.order.dto.OrderStatusResponseDto;

import java.util.List;

public interface OrderService {

	OrderResponseDto createOrder(Long userId);

    List<OrderHistoryResponseDto> getOrderHistory(Long userId);
    
    List<OrderHistoryResponseDto> getOrdersByStatus(
            Long userId,
            String status
    );
    
    OrderStatusResponseDto getOrderStatus(Long orderId);
    
    List<OrderHistoryResponseDto> advancedFilter(
            Long userId,
            String status,
            String orderType,
            String paymentMethod,
            String fromDate,
            String toDate
    );


}
