package com.exam.microservices.order.command.aggregates;

import com.exam.microservices.order.command.commands.*;
import com.exam.microservices.order.command.events.*;
import com.exam.microservices.order.common.dtos.OrderLineDTO;
import com.exam.microservices.order.common.enums.OrderStatus;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Aggregate
@NoArgsConstructor
@Slf4j
public class OrderAggregate {
    @AggregateIdentifier
    private String orderId;
    private String customerId;
    private LocalDate orderDate;
    private LocalDate deliveryDate;
    private String deliveryAddress;
    private OrderStatus status;
    private List<OrderLineDTO> orderLines;

    @CommandHandler
    public OrderAggregate(CreateOrderCommand command) {
        log.info("Creating order for customer: {}", command.getCustomerId());
        
        OrderCreatedEvent event = OrderCreatedEvent.builder()
                .orderId(command.getOrderId())
                .customerId(command.getCustomerId())
                .orderDate(LocalDate.now())
                .deliveryDate(command.getDeliveryDate())
                .deliveryAddress(command.getDeliveryAddress())
                .status(OrderStatus.PENDING)
                .orderLines(command.getOrderLines())
                .createdAt(LocalDateTime.now())
                .build();
        
        AggregateLifecycle.apply(event);
    }

    @CommandHandler
    public void handle(ValidateOrderCommand command) {
        log.info("Validating order: {}", command.getOrderId());
        AggregateLifecycle.apply(new OrderValidatedEvent(command.getOrderId()));
    }

    @CommandHandler
    public void handle(CancelOrderCommand command) {
        log.info("Cancelling order: {}", command.getOrderId());
        AggregateLifecycle.apply(new OrderCancelledEvent(command.getOrderId(), command.getReason()));
    }

    @EventSourcingHandler
    public void on(OrderCreatedEvent event) {
        this.orderId = event.getOrderId();
        this.customerId = event.getCustomerId();
        this.orderDate = event.getOrderDate();
        this.deliveryDate = event.getDeliveryDate();
        this.deliveryAddress = event.getDeliveryAddress();
        this.status = event.getStatus();
        this.orderLines = event.getOrderLines();
    }

    @EventSourcingHandler
    public void on(OrderValidatedEvent event) {
        this.status = OrderStatus.VALIDATED;
    }

    @EventSourcingHandler
    public void on(OrderCancelledEvent event) {
        this.status = OrderStatus.CANCELLED;
    }
}

