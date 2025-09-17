package com.fooddelivery.service;

import com.fooddelivery.entity.OrderEntity;
import com.fooddelivery.queue.OrderMessage;
import com.fooddelivery.repository.OrderRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.Optional;


@Service
@RequiredArgsConstructor
public class InMemoryQueueService {

    private final ConcurrentLinkedQueue<OrderMessage> queue = new ConcurrentLinkedQueue<>();
    private final OrderRepository orderRepository;

    public void push(OrderMessage msg) {
        queue.offer(msg);
    }

    @Scheduled(fixedDelayString = "${queue.poll.delay:2000}")
    public void pollAndProcess() {
        OrderMessage msg;
        while ((msg = queue.poll()) != null) {
            processMessage(msg);
        }
    }

    @Async
    protected void processMessage(OrderMessage msg) {
        try {
            Thread.sleep(500);
        } catch (InterruptedException ignored) {}

        Optional<OrderEntity> opt = orderRepository.findById(msg.getOrderId());
        if (opt.isPresent()) {
            OrderEntity order = opt.get();
            order.setStatus("PROCESSED");
            order.setProcessedTime(OffsetDateTime.now());
            orderRepository.save(order);
        }
    }
}