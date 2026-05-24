package com.example.MiniMart.Order_Items;

import com.example.MiniMart.Orders.OrderEntity;
import com.example.MiniMart.Orders.OrderRepository;
import com.example.MiniMart.Orders.OrderStatus;
import com.example.MiniMart.Products.ProductRepository;
import com.example.MiniMart.Products.ProductsEntity;
import com.example.MiniMart.exception.InsufficientStockException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderItemsImple implements OrderItemsInterface {

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Override
    @Transactional
    public OrderItemEntity addorderitem(OrderItemEntity orderItemEntity) {
        validtestock(orderItemEntity);
        OrderItemEntity saved = orderItemRepository.save(orderItemEntity);
        reducestock(saved);
        return saved;
    }

    @Override
    public void validtestock(OrderItemEntity orderItemEntity) {
        ProductsEntity product = productRepository.findById(
                        orderItemEntity.getProductsEntity().getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (product.getStockQuantity() < orderItemEntity.getQuantity()) {
            throw new InsufficientStockException(
                    "Insufficient stock for " + product.getProductName()
                            + ". Available: " + product.getStockQuantity()
                            + ", requested: " + orderItemEntity.getQuantity());
        }
    }

    @Override
    public void reducestock(OrderItemEntity orderItemEntity) {
        ProductsEntity product = productRepository.findById(
                        orderItemEntity.getProductsEntity().getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));
        product.setStockQuantity(product.getStockQuantity() - orderItemEntity.getQuantity());
        productRepository.save(product);
    }

    @Override
    public void addback(OrderItemEntity orderItemEntity) {
        ProductsEntity product = productRepository.findById(
                        orderItemEntity.getProductsEntity().getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));
        product.setStockQuantity(product.getStockQuantity() + orderItemEntity.getQuantity());
        productRepository.save(product);
    }

    @Override
    @Transactional
    public String addToCart(int productId, int quantity, String orderId) {
        ProductsEntity product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (quantity <= 0) {
            throw new RuntimeException("Quantity must be greater than zero");
        }
        if (product.getStockQuantity() < quantity) {
            throw new InsufficientStockException(
                    "Insufficient stock for " + product.getProductName()
                            + ". Available: " + product.getStockQuantity());
        }

        OrderEntity order;
        if (orderId != null && !orderId.isBlank() && !"new".equalsIgnoreCase(orderId)) {
            order = orderRepository.findById(orderId)
                    .orElseThrow(() -> new RuntimeException("Order not found"));
        } else {
            order = new OrderEntity();
            order.setStatus(OrderStatus.PENDING.toString());
            orderRepository.save(order);
        }

        OrderItemEntity item = new OrderItemEntity();
        item.setProductsEntity(product);
        item.setQuantity(quantity);
        item.setUnitPrice(product.getProductPrice());
        item.setOrderEntity(order);
        orderItemRepository.save(item);

        return order.getOrderId();
    }
}
