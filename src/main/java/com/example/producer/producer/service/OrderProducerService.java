package com.example.producer.producer.service;

import com.example.producer.producer.dto.Order;
import com.example.producer.producer.request.OrderRequest;
import com.example.producer.producer.response.OrderResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final KafkaTemplate<String, OrderRequest> kafkaTemplate;

    public OrderResponse sendOrder(Order order) {
        UUID orderId = UUID.randomUUID();
        OrderRequest orderRequest = new OrderRequest(orderId, order.getEmail(), order.getTitle(), order.getAmount());
        kafkaTemplate.send("orders.created", orderRequest);
        return new OrderResponse(orderId, orderRequest.getEmail(), orderRequest.getTitle(), orderRequest.getAmount());
    }
}
