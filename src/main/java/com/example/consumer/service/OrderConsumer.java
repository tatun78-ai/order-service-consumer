package com.example.consumer.service;


import com.example.consumer.db.OrderEntity;
import com.example.order_service_producer.model.OrderEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderConsumer {

    private final OrderService orderService;

    private final RedisIdempotencyService idempotencyService;

    @KafkaListener(topics = "orders", groupId = "order-group")
    public void consume(OrderEvent event) {
        System.out.println("Order received: " + event.getOrderId());
        System.out.println("Status received: " + event.getStatus());

        String orderId = event.getOrderId();

        if(idempotencyService.isProcessed(orderId)){
            System.out.println("Duplicate event ignored: " + orderId);
            return;
        }
        System.out.println("Processing order: " + event);

        OrderEntity order = new OrderEntity();
        order.setStatus(event.getStatus());
        order.setPrice(event.getPrice());
        order.setStatus(event.getStatus());
        order.setProductName(event.getProduct());
        order.setQuantity(event.getQuantity());

        orderService.createOrder(order);

        idempotencyService.markAsProcessed(orderId);
        // Business logic here
        // Save to DB
        // Send email
        // Call inventory service
    }
}
