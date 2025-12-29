package com.exam.microservices.order.query.controllers;

import com.exam.microservices.order.query.entities.OrderView;
import com.exam.microservices.order.query.queries.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/queries/orders")
@RequiredArgsConstructor
@Slf4j
public class OrderQueryController {

    private final QueryGateway queryGateway;

    @GetMapping
    public CompletableFuture<ResponseEntity<List<OrderView>>> getAllOrders() {
        log.info("Fetching all orders");
        return queryGateway.query(
                new GetAllOrdersQuery(),
                ResponseTypes.multipleInstancesOf(OrderView.class)
        ).thenApply(ResponseEntity::ok);
    }

    @GetMapping("/{id}")
    public CompletableFuture<ResponseEntity<OrderView>> getOrderById(@PathVariable String id) {
        log.info("Fetching order by ID: {}", id);
        return queryGateway.query(
                new GetOrderByIdQuery(id),
                ResponseTypes.instanceOf(OrderView.class)
        ).thenApply(ResponseEntity::ok);
    }

    @GetMapping("/customer/{customerId}")
    public CompletableFuture<ResponseEntity<List<OrderView>>> getOrdersByCustomer(@PathVariable String customerId) {
        log.info("Fetching orders for customer: {}", customerId);
        return queryGateway.query(
                new GetOrdersByCustomerQuery(customerId),
                ResponseTypes.multipleInstancesOf(OrderView.class)
        ).thenApply(ResponseEntity::ok);
    }
}

