package com.exam.microservices.order.command.commands;

import com.exam.microservices.order.common.dtos.OrderLineDTO;
import lombok.*;
import org.axonframework.modelling.command.TargetAggregateIdentifier;
import java.time.LocalDate;
import java.util.List;

@Data
@Builder
public class CreateOrderCommand {
    @TargetAggregateIdentifier
    private String orderId;
    private String customerId;
    private LocalDate deliveryDate;
    private String deliveryAddress;
    private List<OrderLineDTO> orderLines;
}

