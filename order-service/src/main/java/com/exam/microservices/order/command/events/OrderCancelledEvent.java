package com.exam.microservices.order.command.events;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderCancelledEvent {
    private String orderId;
    private String reason;
}

