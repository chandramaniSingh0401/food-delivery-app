package com.fooddelivery.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

import lombok.Data;

@Data
@Entity
@Table(name = "orders")
public class OrderEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "customer_name", nullable = false, length = 200)
    private String customerName;

    @Column(name = "items", columnDefinition = "TEXT", nullable = false)
    private String items; // store as JSON string or CSV

    @Column(name = "total_amount", nullable = false)
    private BigDecimal totalAmount;

    @Column(name = "order_time", nullable = false)
    private OffsetDateTime orderTime;

    @Column(name = "status", nullable = false, length = 50)
    private String status; // PENDING, PROCESSING, PROCESSED, CANCELLED

    @Column(name = "processed_time")
    private OffsetDateTime processedTime;

    // constructors, getters, setters
    public OrderEntity() {}

}