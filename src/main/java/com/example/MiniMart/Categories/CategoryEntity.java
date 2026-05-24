package com.example.MiniMart.Categories;


import com.example.MiniMart.Products.ProductsEntity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "categories")
public class CategoryEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int categoryId;

    @Column(name = "name", length = 50)
    private String categoryName;

    @Column(length = 200)
    private String description;

    @OneToMany(mappedBy = "categoryEntity")
    @JsonIgnore
    private List<ProductsEntity> products;
}
