package com.fooddelivery.dto;


import lombok.Data;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Data
public class OrderResponse {
    private Long id;
    private String customerName;
    private String items;
    private BigDecimal totalAmount;
    private OffsetDateTime orderTime;
    private String status;
    private OffsetDateTime processedTime;

}