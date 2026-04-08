package com.example.consumer.db;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="payments")
@Data
public class PaymentEntity {

    @Id
    @GeneratedValue
    private Long paymentId;

    private Long orderId;
    private Double total;
    private String status;
}
