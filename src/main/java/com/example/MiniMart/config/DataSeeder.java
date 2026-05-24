package com.example.MiniMart.config;

import com.example.MiniMart.Categories.CategoryEntity;
import com.example.MiniMart.Categories.CategoryRepository;
import com.example.MiniMart.Customers.CustomerEntity;
import com.example.MiniMart.Customers.CustomerRepository;
import com.example.MiniMart.Orders.OrderImple;
import com.example.MiniMart.Orders.OrderRepository;
import com.example.MiniMart.Products.ProductRepository;
import com.example.MiniMart.Products.ProductsEntity;
import com.example.MiniMart.dto.CreateOrderRequest;
import com.example.MiniMart.dto.OrderLineRequest;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Configuration
public class DataSeeder {

    private static final String[][] CATEGORIES = {
            {"Electronics", "Gadgets and devices"},
            {"Grocery", "Daily food essentials"},
            {"Fashion", "Clothing and accessories"},
            {"Books", "Books and magazines"},
            {"Home & Kitchen", "Home appliances and utensils"},
            {"Sports", "Sports and fitness gear"},
            {"Beauty", "Personal care products"},
            {"Toys", "Kids toys and games"},
            {"Stationery", "Office and school supplies"},
            {"Beverages", "Drinks and juices"}
    };

    private static final String[][] PRODUCTS = {
            {"Laptop", "LAP0000001", "55000.00", "12"},
            {"Smartphone", "PHN0000002", "25000.00", "20"},
            {"Rice 5kg", "RIC0000003", "450.00", "50"},
            {"Tomato 1kg", "TOM0000004", "40.00", "30"},
            {"Jeans", "JEA0000005", "1200.00", "25"},
            {"Notebook", "BOK0000006", "80.00", "40"},
            {"Blender", "BLD0000007", "3500.00", "15"},
            {"Football", "FTB0000008", "900.00", "18"},
            {"Shampoo", "SHP0000009", "250.00", "35"},
            {"Cola 2L", "COL0000010", "90.00", "60"}
    };

    private static final String[][] CUSTOMERS = {
            {"Rahul Sharma", "9876543210", "rahul@example.com"},
            {"Priya Singh", "9876543211", "priya@example.com"},
            {"Amit Kumar", "9876543212", "amit@example.com"},
            {"Sneha Patel", "9876543213", "sneha@example.com"},
            {"Vikram Reddy", "9876543214", "vikram@example.com"},
            {"Anita Das", "9876543215", "anita@example.com"},
            {"Rohan Mehta", "9876543216", "rohan@example.com"},
            {"Kavya Nair", "9876543217", "kavya@example.com"},
            {"Arjun Gill", "9876543218", "arjun@example.com"},
            {"Meera Joshi", "9876543219", "meera@example.com"}
    };

    @Bean
    CommandLineRunner seedData(
            CategoryRepository categoryRepository,
            ProductRepository productRepository,
            CustomerRepository customerRepository,
            OrderRepository orderRepository,
            OrderImple orderImple) {
        return args -> {
            List<CategoryEntity> categories = ensureCategories(categoryRepository);
            ensureProducts(productRepository, categories);
            List<CustomerEntity> customers = ensureCustomers(customerRepository);
            ensureOrders(orderRepository, orderImple, customers, productRepository);
        };
    }

    private List<CategoryEntity> ensureCategories(CategoryRepository repo) {
        List<CategoryEntity> existing = repo.findAll();
        for (int i = existing.size(); i < 10; i++) {
            CategoryEntity c = new CategoryEntity();
            c.setCategoryName(CATEGORIES[i][0]);
            c.setDescription(CATEGORIES[i][1]);
            existing.add(repo.save(c));
        }
        return repo.findAll();
    }

    private void ensureProducts(ProductRepository repo, List<CategoryEntity> categories) {
        long count = repo.count();
        for (int i = (int) count; i < 10; i++) {
            CategoryEntity category = categories.get(i % categories.size());
            ProductsEntity p = new ProductsEntity();
            p.setProductName(PRODUCTS[i][0]);
            p.setSku(PRODUCTS[i][1]);
            p.setProductPrice(new BigDecimal(PRODUCTS[i][2]));
            p.setStockQuantity(Integer.parseInt(PRODUCTS[i][3]));
            p.setCategoryEntity(category);
            repo.save(p);
        }
    }

    private List<CustomerEntity> ensureCustomers(CustomerRepository repo) {
        List<CustomerEntity> existing = repo.findAll();
        for (int i = existing.size(); i < 10; i++) {
            CustomerEntity c = new CustomerEntity();
            c.setCustomerName(CUSTOMERS[i][0]);
            c.setCustomerPhone(CUSTOMERS[i][1]);
            c.setCustomerEmail(CUSTOMERS[i][2]);
            existing.add(repo.save(c));
        }
        return repo.findAll();
    }

    private void ensureOrders(
            OrderRepository orderRepository,
            OrderImple orderImple,
            List<CustomerEntity> customers,
            ProductRepository productRepository) {
        long orderCount = orderRepository.count();
        if (orderCount >= 10) {
            return;
        }

        List<ProductsEntity> products = productRepository.findAll();
        if (products.isEmpty() || customers.isEmpty()) {
            return;
        }

        int toCreate = 10 - (int) orderCount;
        for (int i = 0; i < toCreate; i++) {
            CustomerEntity customer = customers.get(i % customers.size());
            ProductsEntity product = products.get(i % products.size());

            if (product.getStockQuantity() < 1) {
                continue;
            }

            CreateOrderRequest request = new CreateOrderRequest();
            request.setCustomerId(customer.getCustomerId());
            request.setItems(List.of(new OrderLineRequest(product.getProductId(), 1)));

            try {
                orderImple.createOrder(request);
            } catch (Exception ignored) {
                // Skip if stock or other validation fails during seed
            }
        }
    }
}
