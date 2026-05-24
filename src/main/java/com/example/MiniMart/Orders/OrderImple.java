package com.example.MiniMart.Orders;

import com.example.MiniMart.Customers.CustomerEntity;
import com.example.MiniMart.Customers.CustomerRepository;
import com.example.MiniMart.Order_Items.OrderItemEntity;
import com.example.MiniMart.Order_Items.OrderItemRepository;
import com.example.MiniMart.Products.ProductRepository;
import com.example.MiniMart.Products.ProductsEntity;
import com.example.MiniMart.dto.CreateOrderRequest;
import com.example.MiniMart.dto.OrderDetailDTO;
import com.example.MiniMart.dto.OrderItemDTO;
import com.example.MiniMart.dto.OrderLineRequest;
import com.example.MiniMart.exception.InsufficientStockException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderImple implements OrderInterface {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Override
    @Transactional
    public OrderEntity createOrder(CreateOrderRequest request) {
        if (request.getCustomerId() == null || request.getCustomerId().isBlank()) {
            throw new RuntimeException("Customer is required");
        }
        if (request.getItems() == null || request.getItems().isEmpty()) {
            throw new RuntimeException("At least one order item is required");
        }

        CustomerEntity customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        for (OrderLineRequest line : request.getItems()) {
            ProductsEntity product = productRepository.findById(line.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found: " + line.getProductId()));
            if (line.getQuantity() <= 0) {
                throw new RuntimeException("Quantity must be greater than zero");
            }
            if (product.getStockQuantity() < line.getQuantity()) {
                throw new InsufficientStockException(
                        "Insufficient stock for " + product.getProductName()
                                + ". Available: " + product.getStockQuantity()
                                + ", requested: " + line.getQuantity());
            }
        }

        OrderEntity order = new OrderEntity();
        order.setCustomerEntity(customer);
        order.setStatus(OrderStatus.CONFIRMED.toString());
        order.setTotalAmount(BigDecimal.ZERO);
        OrderEntity savedOrder = orderRepository.save(order);

        BigDecimal total = BigDecimal.ZERO;
        List<OrderItemEntity> savedItems = new ArrayList<>();

        for (OrderLineRequest line : request.getItems()) {
            ProductsEntity product = productRepository.findById(line.getProductId()).orElseThrow();

            OrderItemEntity item = new OrderItemEntity();
            item.setOrderEntity(savedOrder);
            item.setProductsEntity(product);
            item.setQuantity(line.getQuantity());
            item.setUnitPrice(product.getProductPrice());
            savedItems.add(orderItemRepository.save(item));

            BigDecimal lineTotal = product.getProductPrice()
                    .multiply(BigDecimal.valueOf(line.getQuantity()));
            total = total.add(lineTotal);

            product.setStockQuantity(product.getStockQuantity() - line.getQuantity());
            productRepository.save(product);
        }

        savedOrder.setTotalAmount(total);
        return orderRepository.save(savedOrder);
    }

    @Override
    public List<OrderEntity> viewAllOrders() {
        return orderRepository.findAll();
    }

    @Override
    public List<OrderEntity> vieworder(String customerId) {
        return orderRepository.findByCustomerEntity_CustomerId(customerId);
    }

    @Override
    public OrderDetailDTO getOrderDetail(String orderId) {
        OrderEntity order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        List<OrderItemEntity> items = orderItemRepository.findByOrderEntity_OrderId(orderId);
        List<OrderItemDTO> itemDTOs = new ArrayList<>();

        for (OrderItemEntity item : items) {
            ProductsEntity product = item.getProductsEntity();
            BigDecimal lineTotal = item.getUnitPrice()
                    .multiply(BigDecimal.valueOf(item.getQuantity()));

            itemDTOs.add(new OrderItemDTO(
                    item.getOrderItem(),
                    product.getProductId(),
                    product.getProductName(),
                    item.getQuantity(),
                    item.getUnitPrice(),
                    lineTotal
            ));
        }

        String customerName = order.getCustomerEntity() != null
                ? order.getCustomerEntity().getCustomerName()
                : "N/A";
        String customerId = order.getCustomerEntity() != null
                ? order.getCustomerEntity().getCustomerId()
                : null;

        return new OrderDetailDTO(
                order.getOrderId(),
                customerId,
                customerName,
                order.getOrderDate(),
                order.getStatus(),
                order.getTotalAmount(),
                itemDTOs
        );
    }

    @Override
    @Transactional
    public OrderEntity cancelorder(String orderId) {
        OrderEntity order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        if (OrderStatus.CANCELLED.toString().equals(order.getStatus())) {
            throw new RuntimeException("Order is already cancelled");
        }

        List<OrderItemEntity> items = orderItemRepository.findByOrderEntity_OrderId(orderId);
        for (OrderItemEntity item : items) {
            ProductsEntity product = item.getProductsEntity();
            product.setStockQuantity(product.getStockQuantity() + item.getQuantity());
            productRepository.save(product);
        }

        order.setStatus(OrderStatus.CANCELLED.toString());
        return orderRepository.save(order);
    }
}
