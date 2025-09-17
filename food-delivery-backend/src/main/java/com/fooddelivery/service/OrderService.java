package com.fooddelivery.service;

import com.fooddelivery.dto.CreateOrderRequest;
import com.fooddelivery.dto.OrderResponse;
import com.fooddelivery.entity.OrderEntity;
import com.fooddelivery.exception.OrderNotFoundException;
import com.fooddelivery.queue.OrderMessage;
import com.fooddelivery.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final InMemoryQueueService queueService;

    @Transactional
    public OrderResponse createOrder(CreateOrderRequest req) {
        OrderEntity e = new OrderEntity();
        e.setCustomerName(req.getCustomerName());
        e.setItems(req.getItems());
        e.setTotalAmount(req.getTotalAmount());
        e.setOrderTime(req.getOrderTime() != null ? req.getOrderTime() : OffsetDateTime.now());
        e.setStatus("PENDING");
        OrderEntity saved = orderRepository.save(e);

        // push to queue for async processing
        queueService.push(new OrderMessage(saved.getId()));
        return toResponse(saved);
    }

    public Page<OrderEntity> listOrders(Pageable pageable) {
        return orderRepository.findAll(pageable);
    }

    @Transactional
    public OrderResponse updateStatus(Long id, String newStatus) {
        OrderEntity e = orderRepository.findById(id).orElseThrow(() -> new OrderNotFoundException("Order not found"));
        e.setStatus(newStatus);
        if ("PROCESSED".equalsIgnoreCase(newStatus)) {
            e.setProcessedTime(OffsetDateTime.now());
        }
        orderRepository.save(e);
        return toResponse(e);
    }

    public OrderResponse getOrder(Long id) {
        OrderEntity e = orderRepository.findById(id).orElseThrow(() -> new OrderNotFoundException("Order not found"));
        return toResponse(e);
    }

    private OrderResponse toResponse(OrderEntity e) {
        OrderResponse r = new OrderResponse();
        r.setId(e.getId());
        r.setCustomerName(e.getCustomerName());
        r.setItems(e.getItems());
        r.setTotalAmount(e.getTotalAmount());
        r.setOrderTime(e.getOrderTime());
        r.setStatus(e.getStatus());
        r.setProcessedTime(e.getProcessedTime());
        return r;
    }
}