package com.exam.microservices.order.command.events;

import com.exam.microservices.order.common.dtos.OrderLineDTO;
import com.exam.microservices.order.common.enums.OrderStatus;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderCreatedEvent {
    private String orderId;
    private String customerId;
    private LocalDate orderDate;
    private LocalDate deliveryDate;
    private String deliveryAddress;
    private OrderStatus status;
    private List<OrderLineDTO> orderLines;
    private LocalDateTime createdAt;
}

