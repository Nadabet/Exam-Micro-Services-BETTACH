package com.exam.microservices.order.query.queries;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GetOrderByIdQuery {
    private String orderId;
}

