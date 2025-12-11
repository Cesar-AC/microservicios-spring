package com.example.orderservice.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long userId;

    private String username;

    @Column(nullable = false)
    private BigDecimal totalAmount;

    private LocalDateTime orderDate;

    private String status; // PENDING, COMPLETED, CANCELLED

    public Order() {
        this.orderDate = LocalDateTime.now();
        this.status = "COMPLETED"; // Auto-complete for demo
    }

    public Order(Long userId, String username, BigDecimal totalAmount) {
        this.userId = userId;
        this.username = username;
        this.totalAmount = totalAmount;
        this.orderDate = LocalDateTime.now();
        this.status = "COMPLETED";
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }
    public LocalDateTime getOrderDate() { return orderDate; }
    public void setOrderDate(LocalDateTime orderDate) { this.orderDate = orderDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
