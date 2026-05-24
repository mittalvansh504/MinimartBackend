package com.example.MiniMart.Categories;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/category")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @GetMapping("/list")
    public List<CategoryEntity> list() {
        return categoryService.listAll();
    }

    @PostMapping("/add")
    public CategoryEntity add(@RequestBody CategoryEntity category) {
        return categoryService.add(category);
    }

    @PutMapping("/update/{categoryId}")
    public CategoryEntity update(@PathVariable int categoryId, @RequestBody CategoryEntity category) {
        return categoryService.update(categoryId, category);
    }

    @DeleteMapping("/delete/{categoryId}")
    public String delete(@PathVariable int categoryId) {
        categoryService.delete(categoryId);
        return "Category deleted successfully";
    }
}
