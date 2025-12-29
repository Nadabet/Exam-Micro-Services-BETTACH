package com.exam.microservices.order.command.events;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderValidatedEvent {
    private String orderId;
}

