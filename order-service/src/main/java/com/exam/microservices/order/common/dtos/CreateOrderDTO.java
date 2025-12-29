package com.exam.microservices.order.common.dtos;

import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateOrderDTO {
    @NotBlank
    private String customerId;
    
    @Future
    private LocalDate deliveryDate;
    
    @NotBlank
    private String deliveryAddress;
    
    @NotEmpty
    private List<OrderLineDTO> orderLines;
}

