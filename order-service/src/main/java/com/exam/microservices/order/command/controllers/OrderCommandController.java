package com.exam.microservices.order.command.controllers;

import com.exam.microservices.order.command.commands.*;
import com.exam.microservices.order.common.dtos.CreateOrderDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/orders")
@RequiredArgsConstructor
@Slf4j
public class OrderCommandController {
    private final CommandGateway commandGateway;

    @PostMapping
    public CompletableFuture<ResponseEntity<String>> createOrder(@Valid @RequestBody CreateOrderDTO dto) {
        String orderId = UUID.randomUUID().toString();
        CreateOrderCommand command = CreateOrderCommand.builder()
                .orderId(orderId)
                .customerId(dto.getCustomerId())
                .deliveryDate(dto.getDeliveryDate())
                .deliveryAddress(dto.getDeliveryAddress())
                .orderLines(dto.getOrderLines())
                .build();
        
        return commandGateway.send(command)
                .thenApply(r -> ResponseEntity.status(HttpStatus.CREATED).body(orderId));
    }

    @PutMapping("/{id}/validate")
    public CompletableFuture<ResponseEntity<String>> validateOrder(@PathVariable String id) {
        return commandGateway.send(new ValidateOrderCommand(id))
                .thenApply(r -> ResponseEntity.ok("Order validated"));
    }

    @PutMapping("/{id}/cancel")
    public CompletableFuture<ResponseEntity<String>> cancelOrder(@PathVariable String id, @RequestParam String reason) {
        return commandGateway.send(new CancelOrderCommand(id, reason))
                .thenApply(r -> ResponseEntity.ok("Order cancelled"));
    }
}

