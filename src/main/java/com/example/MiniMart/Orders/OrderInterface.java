package com.example.MiniMart.Orders;

import com.example.MiniMart.dto.CreateOrderRequest;
import com.example.MiniMart.dto.OrderDetailDTO;

import java.util.List;

public interface OrderInterface {
    OrderEntity createOrder(CreateOrderRequest request);

    List<OrderEntity> viewAllOrders();

    List<OrderEntity> vieworder(String customerId);

    OrderDetailDTO getOrderDetail(String orderId);

    OrderEntity cancelorder(String orderId);
}
