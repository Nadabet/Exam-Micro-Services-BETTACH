package com.exam.microservices.order.query.projections;

import com.exam.microservices.order.command.events.*;
import com.exam.microservices.order.common.enums.OrderStatus;
import com.exam.microservices.order.query.entities.*;
import com.exam.microservices.order.query.queries.*;
import com.exam.microservices.order.query.repositories.OrderViewRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
@Slf4j
public class OrderProjection {
    private final OrderViewRepository repository;

    @EventHandler
    public void on(OrderCreatedEvent event) {
        log.info("Projecting OrderCreatedEvent: {}", event.getOrderId());
        
        OrderView order = OrderView.builder()
                .id(event.getOrderId())
                .customerId(event.getCustomerId())
                .orderDate(event.getOrderDate())
                .deliveryDate(event.getDeliveryDate())
                .deliveryAddress(event.getDeliveryAddress())
                .status(event.getStatus())
                .createdAt(event.getCreatedAt())
                .build();
        
        order.setOrderLines(event.getOrderLines().stream()
                .map(line -> OrderLineView.builder()
                        .order(order)
                        .productId(line.getProductId())
                        .quantity(line.getQuantity())
                        .unitPrice(line.getUnitPrice())
                        .discount(line.getDiscount())
                        .build())
                .collect(Collectors.toList()));
        
        repository.save(order);
    }

    @EventHandler
    public void on(OrderValidatedEvent event) {
        repository.findById(event.getOrderId()).ifPresent(order -> {
            order.setStatus(OrderStatus.VALIDATED);
            repository.save(order);
        });
    }

    @EventHandler
    public void on(OrderCancelledEvent event) {
        repository.findById(event.getOrderId()).ifPresent(order -> {
            order.setStatus(OrderStatus.CANCELLED);
            repository.save(order);
        });
    }

    @QueryHandler
    public List<OrderView> handle(GetAllOrdersQuery query) {
        return repository.findAll();
    }

    @QueryHandler
    public OrderView handle(GetOrderByIdQuery query) {
        return repository.findById(query.getOrderId()).orElse(null);
    }

    @QueryHandler
    public List<OrderView> handle(GetOrdersByCustomerQuery query) {
        return repository.findByCustomerId(query.getCustomerId());
    }
}

