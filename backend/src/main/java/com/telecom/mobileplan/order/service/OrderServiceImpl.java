package com.telecom.mobileplan.order.service;

import com.telecom.mobileplan.cart.entity.Cart;
import com.telecom.mobileplan.cart.repository.CartRepository;
import com.telecom.mobileplan.exception.ResourceNotFoundException;
import com.telecom.mobileplan.order.dto.CreateOrderRequestDto;
import com.telecom.mobileplan.order.dto.OrderHistoryResponseDto;
import com.telecom.mobileplan.order.dto.OrderResponseDto;
import com.telecom.mobileplan.order.dto.OrderStatusResponseDto;
import com.telecom.mobileplan.order.entity.Order;
import com.telecom.mobileplan.order.enums.OrderStatus;
import com.telecom.mobileplan.order.enums.OrderType;
import com.telecom.mobileplan.order.repository.OrderRepository;
import com.telecom.mobileplan.payment.enums.PaymentMethod;
import com.telecom.mobileplan.user.entity.User;
import com.telecom.mobileplan.user.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepo;
    private final CartRepository cartRepo;
    private final UserRepository userRepo;

    public OrderServiceImpl(
            OrderRepository orderRepo,
            CartRepository cartRepo,
            UserRepository userRepo) {
        this.orderRepo = orderRepo;
        this.cartRepo = cartRepo;
        this.userRepo = userRepo;
    }

    // =========================
    // CREATE ORDER
    // =========================
    @Override
    @Transactional
    public OrderResponseDto createOrder(Long userId) {

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Cart cart = cartRepo.findByUser(user)
                .orElseThrow(() -> new ResourceNotFoundException("Cart is empty"));

        if (cart.getPlan() == null) {
            throw new IllegalStateException("No plan found in cart");
        }

        Order order = new Order();
        order.setUser(user);
        order.setPlan(cart.getPlan());
        order.setBasePrice(cart.getBasePrice());
        order.setDiscount(cart.getDiscount());
        order.setFinalPrice(cart.getFinalPrice());
        order.setCustomPlan(cart.isCustomPlan());
        order.setCustomizationDetails(cart.getCustomizationDetails());
        order.setStatus(OrderStatus.PAYMENT_PENDING);
        order.setOrderType(OrderType.NEW);

        orderRepo.save(order);
        cartRepo.delete(cart);

        OrderResponseDto response = new OrderResponseDto();
        response.setOrderId(order.getId());
        response.setPlanName(order.getPlan().getPlanName());
        response.setFinalPrice(order.getFinalPrice());
        response.setStatus(order.getStatus().name());

        return response;
    }


    // =========================
    // ORDER HISTORY (ALL)
    // =========================
    @Override
    public List<OrderHistoryResponseDto> getOrderHistory(Long userId) {

        return orderRepo.findByUserIdOrderByCreatedAtDesc(userId)
                .stream()
                .map(this::mapToHistoryDto)
                .toList();
    }

    // =========================
    // ORDER HISTORY BY STATUS
    // =========================
    @Override
    public List<OrderHistoryResponseDto> getOrdersByStatus(
            Long userId,
            String status) {

        OrderStatus orderStatus = OrderStatus.valueOf(status.toUpperCase());

        return orderRepo
                .findByUserIdAndStatusOrderByCreatedAtDesc(userId, orderStatus)
                .stream()
                .map(this::mapToHistoryDto)
                .toList();
    }

    // =========================
    // MAPPER (IMPORTANT)
    // =========================
    private OrderHistoryResponseDto mapToHistoryDto(Order order) {

        OrderHistoryResponseDto dto = new OrderHistoryResponseDto();
        dto.setOrderId(order.getId());
        dto.setPlanName(order.getPlan().getPlanName());
        dto.setAmount(order.getFinalPrice());
        dto.setStatus(order.getStatus().name());
        dto.setOrderedAt(order.getCreatedAt());
        
        dto.setPaymentMethod(
        	    order.getPaymentMethod() != null
        	        ? order.getPaymentMethod().name()
        	        : null
        	);


        return dto;
    }
    
    @Override
    public OrderStatusResponseDto getOrderStatus(Long orderId) {

        Order order = orderRepo.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found"));

        OrderStatusResponseDto dto = new OrderStatusResponseDto();
        dto.setOrderId(order.getId());
        dto.setStatus(order.getStatus().name());
        dto.setUpdatedAt(order.getCreatedAt()); 
        // (for PoC, createdAt is enough)

        return dto;
    }
    
    @Override
    public List<OrderHistoryResponseDto> advancedFilter(
            Long userId,
            String status,
            String orderType,
            String paymentMethod,
            String fromDate,
            String toDate) {

        OrderStatus statusEnum =
                status != null ? OrderStatus.valueOf(status.toUpperCase()) : null;

        OrderType orderTypeEnum =
                orderType != null ? OrderType.valueOf(orderType.toUpperCase()) : null;

        PaymentMethod paymentMethodEnum =
                paymentMethod != null ? PaymentMethod.valueOf(paymentMethod.toUpperCase()) : null;

        LocalDateTime from =
                fromDate != null ? LocalDate.parse(fromDate).atStartOfDay() : null;

        LocalDateTime to =
                toDate != null ? LocalDate.parse(toDate).atTime(23, 59, 59) : null;

        return orderRepo.advancedFilter(
                userId,
                statusEnum,
                orderTypeEnum,
                paymentMethodEnum,
                from,
                to
        ).stream()
         .map(this::mapToHistoryDto)
         .toList();
    }

}
