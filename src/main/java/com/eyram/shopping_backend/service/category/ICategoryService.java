package com.eyram.shopping_backend.service.category;

import com.eyram.shopping_backend.model.Category;

import java.util.List;

public interface ICategoryService {
    Category getCategoryById(Long id);
    Category getCategoryByName(String name);
    List<Category> getAllCategories ();
    Category addCategory(Category  category);
    Category updateCategory(Category category, Long id);
    void deleteCategory(Long id);
}
