package com.example.MiniMart.Products;


import com.example.MiniMart.Categories.CategoryEntity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "products")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class ProductsEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int productId;

    @Column(name = "name", length = 100)
    private String productName;

    @Column(length = 10)
    private String sku;

    @Column(name = "price", precision = 10, scale = 2)
    private BigDecimal productPrice;

    @Column(name = "stock_qty")
    private int stockQuantity;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private CategoryEntity categoryEntity;
}
