package com.telecom.mobileplan.order.repository;

import com.telecom.mobileplan.order.entity.Order;
import com.telecom.mobileplan.order.enums.OrderStatus;
import com.telecom.mobileplan.order.enums.OrderType;
import com.telecom.mobileplan.payment.enums.PaymentMethod;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserIdOrderByCreatedAtDesc(Long userId);
    long countByUserIdAndStatus(Long userId, OrderStatus status);
    long countByUserIdAndStatusIn(Long userId, List<OrderStatus> statuses);
    
    Optional<Order> findTopByUserIdAndStatusOrderByCreatedAtDesc(
            Long userId, OrderStatus status);
    
    List<Order> findByStatus(OrderStatus status);
    
    List<Order> findByUserIdAndStatusOrderByCreatedAtDesc(
            Long userId,
            OrderStatus status
    );
    
    @Query("""
    		SELECT o FROM Order o
    		WHERE o.user.id = :userId
    		AND (:status IS NULL OR o.status = :status)
    		AND (:orderType IS NULL OR o.orderType = :orderType)
    		AND (:paymentMethod IS NULL OR o.paymentMethod = :paymentMethod)
    		AND (:fromDate IS NULL OR o.createdAt >= :fromDate)
    		AND (:toDate IS NULL OR o.createdAt <= :toDate)
    		ORDER BY o.createdAt DESC
    		""")
    		List<Order> advancedFilter(
    		        @Param("userId") Long userId,
    		        @Param("status") OrderStatus status,
    		        @Param("orderType") OrderType orderType,
    		        @Param("paymentMethod") PaymentMethod paymentMethod,
    		        @Param("fromDate") LocalDateTime fromDate,
    		        @Param("toDate") LocalDateTime toDate
    		);


}
