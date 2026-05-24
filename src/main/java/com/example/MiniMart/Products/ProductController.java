package com.example.MiniMart.Products;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private ProductInterface productInterface;

    @PostMapping("/addproduct")
    public ProductsEntity addproduct(@RequestBody ProductsEntity productsEntity) {
        return productInterface.addproduct(productsEntity);
    }

    @PutMapping("/update/{productId}")
    public ProductsEntity updateproduct(@PathVariable int productId, @RequestBody ProductsEntity productsEntity){
        return productInterface.updateproduct(productId, productsEntity);
    }

    @DeleteMapping("/delete/{productId}")
    public String deleproduct(@PathVariable int productId){
        productInterface.deleteproduct(productId);
        return "Product Delete Successfully";
    }

    @GetMapping("/viewproducts")
    public List<ProductsEntity> viewproduct(){
        return productInterface.viewproduct();
    }

    @GetMapping("/viewproduct/{categoryId}")
    public List<ProductsEntity> viewproductbycartegory(@PathVariable int categoryId){
        return productInterface.viewproductbycategory(categoryId);
    }

    @GetMapping("/low-stock")
    public List<ProductsEntity> lowStock(@RequestParam(defaultValue = "5") int threshold) {
        return productInterface.lowStock(threshold);
    }

}
