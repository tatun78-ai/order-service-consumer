package com.example.order_service_producer.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderEvent {
    private String orderId;
    private String product;
    private int quantity;
    private double price;
    private String status;
}
