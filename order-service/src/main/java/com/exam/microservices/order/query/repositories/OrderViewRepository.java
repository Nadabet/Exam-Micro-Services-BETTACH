package com.exam.microservices.order.query.repositories;

import com.exam.microservices.order.common.enums.OrderStatus;
import com.exam.microservices.order.query.entities.OrderView;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderViewRepository extends JpaRepository<OrderView, String> {
    List<OrderView> findByCustomerId(String customerId);
    List<OrderView> findByStatus(OrderStatus status);
}

