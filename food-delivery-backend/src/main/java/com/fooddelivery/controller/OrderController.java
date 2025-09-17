package com.fooddelivery.controller;


import com.fooddelivery.dto.CreateOrderRequest;
import com.fooddelivery.dto.OrderResponse;
import com.fooddelivery.dto.UpdateOrderStatusRequest;
import com.fooddelivery.entity.OrderEntity;
import com.fooddelivery.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService svc;

    @PostMapping
    public ResponseEntity<OrderResponse> placeOrder(@RequestBody @Valid CreateOrderRequest req) {
        OrderResponse resp = svc.createOrder(req);
        return ResponseEntity.status(HttpStatus.CREATED).body(resp);
    }

    @GetMapping
    public ResponseEntity<Page<OrderEntity>> listOrders(Pageable pageable) {
        Page<OrderEntity> page = svc.listOrders(pageable);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponse> getOrder(@PathVariable Long id) {
        return ResponseEntity.ok(svc.getOrder(id));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<OrderResponse> updateStatus(@PathVariable Long id, @RequestBody @Valid UpdateOrderStatusRequest req) {
        OrderResponse resp = svc.updateStatus(id, req.getStatus());
        return ResponseEntity.ok(resp);
    }
}