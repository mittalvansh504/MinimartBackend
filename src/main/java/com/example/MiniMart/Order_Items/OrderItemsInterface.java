package com.example.MiniMart.Order_Items;

import com.example.MiniMart.Orders.OrderEntity;

public interface OrderItemsInterface {
    OrderItemEntity addorderitem(OrderItemEntity orderItemEntity);

    void validtestock(OrderItemEntity orderItemEntity);

    void reducestock(OrderItemEntity orderItemEntity);

    void addback(OrderItemEntity orderItemEntity);

    String addToCart(int productId, int quantity, String orderId);
}
