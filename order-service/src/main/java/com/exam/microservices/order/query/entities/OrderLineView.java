package com.exam.microservices.order.query.entities;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "order_line_view")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderLineView {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "order_id")
    private OrderView order;
    
    private String productId;
    private Integer quantity;
    private BigDecimal unitPrice;
    private BigDecimal discount;
}

