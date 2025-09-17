package com.fooddelivery.queue;

import lombok.Data;

@Data
public class OrderMessage {

    private Long orderId;
    public OrderMessage(Long orderId) { this.orderId = orderId; }

}