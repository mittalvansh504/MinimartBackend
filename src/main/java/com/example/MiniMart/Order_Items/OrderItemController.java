package com.example.MiniMart.Order_Items;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orderitem")
public class OrderItemController {

    @Autowired
    private OrderItemsInterface orderItemsInterface;

    @PostMapping("/add")
    public OrderItemEntity addorderitem(@RequestBody OrderItemEntity orderItemEntity){
        return orderItemsInterface.addorderitem(orderItemEntity);
    }

    @PostMapping("/add-to-cart/{productId}/{quantity}/{orderId}")
    public String addToCart(@PathVariable String productId, @PathVariable String quantity, @PathVariable String orderId) {
        int productIdInt = Integer.parseInt(productId);
        int quantityInt = Integer.parseInt(quantity);
        orderItemsInterface.addToCart(productIdInt, quantityInt, orderId);
        return "Item Added To Cart";
    }
}
