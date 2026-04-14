package com.example.consumer.service;

import com.example.consumer.db.OrderEntity;
import com.example.consumer.db.PaymentEntity;
import com.example.consumer.repository.OrderRepository;
import com.example.consumer.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    @Transactional(rollbackFor = Exception.class)
    public void createOrder(OrderEntity order){
        OrderEntity savedOrder = orderRepository.save(order);

        PaymentEntity payment = new PaymentEntity();
        payment.setOrderId(savedOrder.getOrderId());
        payment.setTotal(order.getPrice() * order.getQuantity());
        payment.setStatus("PAYMENT PROCESSED");

        if(payment.getTotal() > 100){
            throw new RuntimeException("Rolling back order");
        }

        paymentRepository.save(payment);
    }
}
