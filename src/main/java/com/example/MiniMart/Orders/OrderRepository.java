package com.example.MiniMart.Orders;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface OrderRepository extends JpaRepository<OrderEntity, String> {

    List<OrderEntity> findByCustomerEntity_CustomerId(String customerId);

    List<OrderEntity> findByOrderDateBetweenAndStatusNot(
            LocalDateTime start,
            LocalDateTime end,
            String status);
}
