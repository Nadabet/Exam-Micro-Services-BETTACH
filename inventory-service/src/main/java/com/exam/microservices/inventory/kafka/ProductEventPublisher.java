package com.exam.microservices.inventory.kafka;

import com.exam.microservices.inventory.command.events.ProductCreatedEvent;
import com.exam.microservices.inventory.command.events.ProductUpdatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class ProductEventPublisher {
    private final KafkaTemplate<String, Object> kafkaTemplate;
    private static final String TOPIC = "inventory-events";

    @EventHandler
    public void on(ProductCreatedEvent event) {
        log.info("Publishing ProductCreatedEvent to Kafka: {}", event.getId());
        kafkaTemplate.send(TOPIC, event.getId(), event);
    }

    @EventHandler
    public void on(ProductUpdatedEvent event) {
        log.info("Publishing ProductUpdatedEvent to Kafka: {}", event.getId());
        kafkaTemplate.send(TOPIC, event.getId(), event);
    }
}

