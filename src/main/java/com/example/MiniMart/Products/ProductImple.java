package com.example.MiniMart.Products;

import com.example.MiniMart.Categories.CategoryEntity;
import com.example.MiniMart.Categories.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class ProductImple implements ProductInterface{

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public ProductsEntity addproduct(ProductsEntity productsEntity){
        ProductsEntity productsEntity1 = new ProductsEntity();

        productsEntity1.setProductName(productsEntity.getProductName());
        productsEntity1.setSku((productsEntity.getSku()));
        productsEntity1.setProductPrice(productsEntity.getProductPrice());
        productsEntity1.setStockQuantity(productsEntity.getStockQuantity());

        int categoryId = productsEntity.getCategoryEntity().getCategoryId();

        CategoryEntity category = categoryRepository.findById(categoryId).orElse(null);

        productsEntity1.setCategoryEntity(category);

        return productRepository.save(productsEntity1);
    }

    @Override
    public void deleteproduct(int productId){
        productRepository.deleteById(productId);
    }

    @Override
    public ProductsEntity updateproduct(int productId, ProductsEntity productsEntity) {
        ProductsEntity existingProduct = productRepository.findById(productId).orElse(null);

        if(existingProduct != null){
            existingProduct.setProductName(productsEntity.getProductName());
            existingProduct.setSku(productsEntity.getSku());
            existingProduct.setProductPrice(productsEntity.getProductPrice());
            existingProduct.setStockQuantity(productsEntity.getStockQuantity());
            if (productsEntity.getCategoryEntity() != null) {
                int categoryId = productsEntity.getCategoryEntity().getCategoryId();
                CategoryEntity category = categoryRepository.findById(categoryId).orElse(null);
                existingProduct.setCategoryEntity(category);
            }
            return productRepository.save(existingProduct);
        }
        return null;
    }

    @Override
    public List<ProductsEntity> viewproduct() {
        return productRepository.findAll();
    }

    @Override
    public List<ProductsEntity> viewproductbycategory(int categoryId) {
        return productRepository.findByCategoryEntity_CategoryId(categoryId);
    }

    @Override
    public List<ProductsEntity> lowStock(int threshold) {
        return productRepository.findByStockQuantityLessThan(threshold);
    }
}
