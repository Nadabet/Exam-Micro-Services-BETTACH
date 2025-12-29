package com.exam.microservices.order.saga;

import com.exam.microservices.order.command.commands.CancelOrderCommand;
import com.exam.microservices.order.command.commands.ValidateOrderCommand;
import com.exam.microservices.order.command.events.OrderCreatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.modelling.saga.SagaEventHandler;
import org.axonframework.modelling.saga.StartSaga;
import org.axonframework.spring.stereotype.Saga;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * Order Saga - Orchestrates order processing workflow
 * Manages stock reservation and order validation
 */
@Saga
@Slf4j
public class OrderSaga {
    
    @Autowired
    private transient CommandGateway commandGateway;

    @StartSaga
    @SagaEventHandler(associationProperty = "orderId")
    public void handle(OrderCreatedEvent event) {
        log.info("Order Saga started for order: {}", event.getOrderId());
        
        // TODO: Check stock availability
        // For now, auto-validate
        try {
            // Simulate stock check
            boolean stockAvailable = checkStockAvailability(event);
            
            if (stockAvailable) {
                log.info("Stock available, validating order: {}", event.getOrderId());
                commandGateway.send(new ValidateOrderCommand(event.getOrderId()));
            } else {
                log.warn("Stock not available, cancelling order: {}", event.getOrderId());
                commandGateway.send(new CancelOrderCommand(event.getOrderId(), "Stock not available"));
            }
        } catch (Exception e) {
            log.error("Error in saga: {}", e.getMessage());
            commandGateway.send(new CancelOrderCommand(event.getOrderId(), "Error: " + e.getMessage()));
        }
    }
    
    private boolean checkStockAvailability(OrderCreatedEvent event) {
        // Placeholder - will be implemented with Kafka integration
        return true;
    }
}

