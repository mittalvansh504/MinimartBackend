package com.example.MiniMart.Products;

import java.util.List;

public interface ProductInterface {

    ProductsEntity addproduct(ProductsEntity productsEntity);

    void deleteproduct(int productId);

    ProductsEntity updateproduct(int productId, ProductsEntity productsEntity);

    List<ProductsEntity> viewproduct();

    List<ProductsEntity> viewproductbycategory(int categoryId);

    List<ProductsEntity> lowStock(int threshold);
}
