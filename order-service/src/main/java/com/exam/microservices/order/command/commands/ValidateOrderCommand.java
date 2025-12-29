package com.exam.microservices.order.command.commands;

import lombok.*;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ValidateOrderCommand {
    @TargetAggregateIdentifier
    private String orderId;
}

