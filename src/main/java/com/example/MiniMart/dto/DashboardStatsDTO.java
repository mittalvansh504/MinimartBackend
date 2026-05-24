package com.example.MiniMart.dto;

import com.example.MiniMart.Products.ProductsEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DashboardStatsDTO {
    private long totalOrdersToday;
    private BigDecimal totalRevenueToday;
    private List<ProductsEntity> lowStockProducts;
}
