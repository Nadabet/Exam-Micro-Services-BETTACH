package com.exam.microservices.order.query.queries;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GetOrdersByCustomerQuery {
    private String customerId;
}

