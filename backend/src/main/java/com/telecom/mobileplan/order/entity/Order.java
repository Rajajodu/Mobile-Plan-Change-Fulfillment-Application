package com.telecom.mobileplan.order.entity;

import com.telecom.mobileplan.order.enums.OrderStatus;
import com.telecom.mobileplan.order.enums.OrderType;
import com.telecom.mobileplan.payment.enums.PaymentMethod;
import com.telecom.mobileplan.plan.entity.Plan;
import com.telecom.mobileplan.user.entity.User;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ---------- RELATIONS ----------

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "plan_id", nullable = false)
    private Plan plan;

    // ---------- PRICING ----------

    @Column(nullable = false)
    private double basePrice;

    @Column(nullable = false)
    private double discount;

    @Column(nullable = false)
    private double finalPrice;

    // ---------- STATUS ----------

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus status;

    // ---------- AUDIT ----------

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderType orderType;

    
    private boolean customPlan;

    @Column(length = 1000)
    private String customizationDetails;
    
    @Enumerated(EnumType.STRING)
    private PaymentMethod paymentMethod;
    private LocalDateTime activatedAt;



    // ---------- CONSTRUCTOR ----------

    public boolean isCustomPlan() {
		return customPlan;
	}

	public void setCustomPlan(boolean customPlan) {
		this.customPlan = customPlan;
	}

	public String getCustomizationDetails() {
		return customizationDetails;
	}

	public void setCustomizationDetails(String customizationDetails) {
		this.customizationDetails = customizationDetails;
	}

	public Order() {
        // default constructor required by JPA
    }

    // ---------- JPA CALLBACK ----------

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        if (this.status == null) {
            this.status = OrderStatus.CREATED;
        }
    }

    // ---------- GETTERS & SETTERS ----------

    public Long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Plan getPlan() {
        return plan;
    }

    public void setPlan(Plan plan) {
        this.plan = plan;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getFinalPrice() {
        return finalPrice;
    }

    public void setFinalPrice(double finalPrice) {
        this.finalPrice = finalPrice;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

	public OrderType getOrderType() {
		return orderType;
	}

	public void setOrderType(OrderType orderType) {
		this.orderType = orderType;
	}

	public PaymentMethod getPaymentMethod() {
		return paymentMethod;
	}

	public void setPaymentMethod(PaymentMethod paymentMethod) {
		this.paymentMethod = paymentMethod;
	}

	public LocalDateTime getActivatedAt() {
		return activatedAt;
	}

	public void setActivatedAt(LocalDateTime activatedAt) {
		this.activatedAt = activatedAt;
	}
	
	
}
