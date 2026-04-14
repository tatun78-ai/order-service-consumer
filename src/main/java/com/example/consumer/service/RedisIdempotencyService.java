package com.example.consumer.service;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class RedisIdempotencyService {

    private static final String PREFIX = "processed_orders:";
    private static final long TTL = 24; // hours

    private final RedisTemplate<String, Object> redisTemplate;

    public RedisIdempotencyService(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public boolean isProcessed(String orderId) {
        return Boolean.TRUE.equals(
                redisTemplate.hasKey(PREFIX + orderId));
    }

    public void markAsProcessed(String orderId) {
        redisTemplate.opsForValue().set(
                PREFIX + orderId,
                "PROCESSED",
                TTL,
                TimeUnit.HOURS);
    }

}
