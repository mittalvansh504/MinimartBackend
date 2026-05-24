package com.example.MiniMart.Dashboard;

import com.example.MiniMart.Orders.OrderEntity;
import com.example.MiniMart.Orders.OrderRepository;
import com.example.MiniMart.Orders.OrderStatus;
import com.example.MiniMart.Products.ProductRepository;
import com.example.MiniMart.Products.ProductsEntity;
import com.example.MiniMart.dto.DashboardStatsDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
public class DashboardService {

    private static final int DEFAULT_LOW_STOCK_THRESHOLD = 5;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductRepository productRepository;

    public DashboardStatsDTO getStats(int threshold) {
        LocalDate today = LocalDate.now();
        LocalDateTime startOfDay = today.atStartOfDay();
        LocalDateTime endOfDay = today.atTime(LocalTime.MAX);
        List<OrderEntity> todayOrders = orderRepository.findByOrderDateBetweenAndStatusNot(
                startOfDay, endOfDay, OrderStatus.CANCELLED.toString());

        long orderCount = todayOrders.size();
        BigDecimal revenue = todayOrders.stream()
                .map(OrderEntity::getTotalAmount)
                .filter(amount -> amount != null)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        List<ProductsEntity> lowStock = productRepository.findByStockQuantityLessThan(threshold);

        return new DashboardStatsDTO(orderCount, revenue, lowStock);
    }

    public DashboardStatsDTO getStats() {
        return getStats(DEFAULT_LOW_STOCK_THRESHOLD);
    }
}
