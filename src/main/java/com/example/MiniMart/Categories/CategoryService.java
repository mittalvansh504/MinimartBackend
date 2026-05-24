package com.example.MiniMart.Categories;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    public List<CategoryEntity> listAll() {
        return categoryRepository.findAll();
    }

    public CategoryEntity add(CategoryEntity category) {
        CategoryEntity entity = new CategoryEntity();
        entity.setCategoryName(category.getCategoryName());
        entity.setDescription(category.getDescription());
        return categoryRepository.save(entity);
    }

    public CategoryEntity update(int categoryId, CategoryEntity category) {
        CategoryEntity existing = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        existing.setCategoryName(category.getCategoryName());
        existing.setDescription(category.getDescription());
        return categoryRepository.save(existing);
    }

    public void delete(int categoryId) {
        categoryRepository.deleteById(categoryId);
    }
}
