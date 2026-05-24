package com.example.MiniMart.Order_Items;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderItemRepository extends JpaRepository<OrderItemEntity, Integer> {

    List<OrderItemEntity> findByOrderEntity_OrderId(String orderId);
}
