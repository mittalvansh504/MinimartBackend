package com.example.MiniMart.Products;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<ProductsEntity, Integer> {

    List<ProductsEntity> findByCategoryEntity_CategoryId(int categoryId);

    List<ProductsEntity> findByStockQuantityLessThan(int threshold);
}
