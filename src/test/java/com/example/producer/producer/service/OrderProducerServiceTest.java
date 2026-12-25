package com.example.producer.producer.service;

import com.example.producer.ProducerApplicationTests;
import com.example.producer.consumer.dto.OrderResult;
import com.example.producer.consumer.service.OrderConsumerService;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;

import java.util.UUID;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

@Slf4j
class OrderServiceTest extends ProducerApplicationTests {
    @Autowired
    private OrderConsumerService orderService;

    @Test
    public void sendOrder_HappyPath() {
        var order = new OrderResult(UUID.randomUUID(), "123@mail.ru", "Калоша", 1, "ACCEPTED");
        var response = orderService.processOrder(order);

        assertEquals(order.getEmail(), response.getEmail());
        assertEquals(order.getTitle(), response.getTitle());
        assertEquals(order.getAmount(), response.getAmount());

        log.info("Заказ: {} отправлен", response);
    }

    @ParameterizedTest
    @MethodSource("sourceData")
    public void sendOrder_StatusRejected(OrderResult order) {
        var response = orderService.processOrder(order);

        assertEquals("REJECTED", response.getStatus());

        log.info("Статус заказа {} - {}", response.getUuid(), response.getStatus());
    }

    @ParameterizedTest
    @MethodSource("sourceDataEmail")
    public void sendOrder_BadRequest(OrderResult order) {
        var response = orderService.processOrder(order);

        assertNull(order.getEmail());

        log.info("Поле 'Email' заказа {} не заполнено", response.getUuid());
    }

    static Stream<Arguments> sourceDataEmail() {
        return Stream.of(
                Arguments.of(new OrderResult(UUID.randomUUID(), null, "Ведро", 0, null))
        );
    }

    static Stream<Arguments> sourceData() {
        return Stream.of(
                Arguments.of(new OrderResult(UUID.randomUUID(), "kirya@Yandex.ru", "Ложка", -1, null))
        );
    }

    @KafkaListener(topics = "orders.processed")
    public void check(OrderResult orderResult) {
        if (orderResult.getUuid() != null) {
            processedTopic.put(orderResult.getUuid(), orderResult);
        }
    }
}