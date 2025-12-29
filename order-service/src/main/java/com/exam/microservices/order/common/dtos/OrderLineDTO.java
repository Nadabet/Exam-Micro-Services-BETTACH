package com.exam.microservices.order.common.dtos;

import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderLineDTO {
    private String productId;
    
    @NotNull
    @Min(1)
    private Integer quantity;
    
    @NotNull
    @DecimalMin("0.0")
    private BigDecimal unitPrice;
    
    @DecimalMin("0.0")
    @DecimalMax("100.0")
    private BigDecimal discount;
}

