package com.exam.microservices.order.kafka;

import com.exam.microservices.order.command.events.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class OrderEventPublisher {
    private final KafkaTemplate<String, Object> kafkaTemplate;
    private static final String TOPIC = "order-events";

    @EventHandler
    public void on(OrderCreatedEvent event) {
        log.info("Publishing OrderCreatedEvent to Kafka: {}", event.getOrderId());
        kafkaTemplate.send(TOPIC, event.getOrderId(), event);
    }

    @EventHandler
    public void on(OrderValidatedEvent event) {
        log.info("Publishing OrderValidatedEvent to Kafka: {}", event.getOrderId());
        kafkaTemplate.send(TOPIC, event.getOrderId(), event);
    }

    @EventHandler
    public void on(OrderCancelledEvent event) {
        log.info("Publishing OrderCancelledEvent to Kafka: {}", event.getOrderId());
        kafkaTemplate.send(TOPIC, event.getOrderId(), event);
    }
}

