package com.example.MiniMart.Orders;

import com.example.MiniMart.dto.CreateOrderRequest;
import com.example.MiniMart.dto.OrderDetailDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/order")
@RestController
public class OrderController {

    @Autowired
    private OrderInterface orderInterface;

    @PostMapping("/create")
    public OrderEntity createOrder(@RequestBody CreateOrderRequest request) {
        return orderInterface.createOrder(request);
    }

    @GetMapping("/all")
    public List<OrderEntity> viewAllOrders() {
        return orderInterface.viewAllOrders();
    }

    @GetMapping("/{orderId}")
    public OrderDetailDTO getOrderDetail(@PathVariable String orderId) {
        return orderInterface.getOrderDetail(orderId);
    }

    @GetMapping("/vieworders/{customerId}")
    public List<OrderEntity> vieworder(@PathVariable String customerId) {
        return orderInterface.vieworder(customerId);
    }

    @PutMapping("/cancel/{orderId}")
    public OrderEntity cancelorder(@PathVariable String orderId) {
        return orderInterface.cancelorder(orderId);
    }
}
