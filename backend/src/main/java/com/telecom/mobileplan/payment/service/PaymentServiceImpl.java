package com.telecom.mobileplan.payment.service;

import com.telecom.mobileplan.activation.service.ActivationService;
import com.telecom.mobileplan.email.EmailService;
import com.telecom.mobileplan.notification.service.NotificationService;
import com.telecom.mobileplan.order.entity.Order;
import com.telecom.mobileplan.order.enums.OrderStatus;
import com.telecom.mobileplan.order.repository.OrderRepository;
import com.telecom.mobileplan.payment.dto.PaymentRequestDto;
import com.telecom.mobileplan.payment.dto.PaymentResponseDto;
import com.telecom.mobileplan.payment.entity.Payment;
import com.telecom.mobileplan.payment.enums.PaymentMethod;
import com.telecom.mobileplan.payment.repository.PaymentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class PaymentServiceImpl implements PaymentService {

    private final OrderRepository orderRepository;
    private final PaymentRepository paymentRepository;
    private final ActivationService activationService;
    private final NotificationService notificationService;
    private final EmailService emailService;

    public PaymentServiceImpl(
            OrderRepository orderRepository,
            PaymentRepository paymentRepository,
            ActivationService activationService,
            NotificationService notificationService,
            EmailService emailService
    ) {
        this.orderRepository = orderRepository;
        this.paymentRepository = paymentRepository;
        this.activationService = activationService;
        this.notificationService = notificationService;
        this.emailService = emailService;
    }

    @Override
    @Transactional
    public PaymentResponseDto makePayment(PaymentRequestDto request) {

        Order order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() -> new RuntimeException("Order not found"));

        if (order.getStatus() != OrderStatus.PAYMENT_PENDING) {
            throw new RuntimeException("Invalid order state");
        }

        if (Double.compare(order.getFinalPrice(), request.getAmount()) != 0) {
            throw new RuntimeException("Invalid payment amount");
        }

        // 1️⃣ Save Payment
        Payment payment = new Payment();
        payment.setOrder(order);
        payment.setAmount(request.getAmount());
        payment.setMethod(PaymentMethod.valueOf(request.getMethod()));
        payment.setStatus("SUCCESS");
        paymentRepository.save(payment);

        // 2️⃣ Update Order Status
        order.setStatus(OrderStatus.PAID);
        order.setPaymentMethod(payment.getMethod());
        orderRepository.save(order);

        // 3️⃣ Activate Order
        activationService.activateOrder(order.getId());

        // ==================================================
        // 🔥 4️⃣ SEND NOTIFICATIONS
        // ==================================================

        // A. Send In-App Notification
        String notifTitle = "Recharge Successful ✅";
        String notifMessage = "Your payment of ₹" + order.getFinalPrice() + 
                              " for plan '" + order.getPlan().getPlanName() + "' was successful.";

        notificationService.sendNotification(
                order.getUser().getId(),
                notifTitle,
                notifMessage
        );

        // B. Send Email Notification
        if (order.getUser().isEmailEnabled()) {
            
            // ✅ FIX: Use getEmail() for the name parameter to avoid errors
            String userName = order.getUser().getEmail(); 
            // If you later add a name field to User entity, you can change this back to:
            // String userName = order.getUser().getName();

            emailService.sendOrderConfirmation(
                    order.getUser().getEmail(),
                    userName, 
                    order.getPlan().getPlanName(),
                    String.valueOf(order.getFinalPrice()),
                    String.valueOf(order.getId())
            );
        }

        // 5️⃣ Return Response
        PaymentResponseDto response = new PaymentResponseDto();
        response.setPaymentId(payment.getId());
        response.setAmount(payment.getAmount());
        response.setStatus("SUCCESS");

        return response;
    }
}