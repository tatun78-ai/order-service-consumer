package com.example.consumer.service;


import com.example.order_service_producer.model.OrderEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumer {

    @KafkaListener(topics = "orders", groupId = "order-group")
    public void consume(OrderEvent event) {
        System.out.println("Order received: " + event.getOrderId());

        // Business logic here
        // Save to DB
        // Send email
        // Call inventory service
    }
}
