package com.eyram.shopping_backend.service.category;

import com.eyram.shopping_backend.exception.AlreadyExistsException;
import com.eyram.shopping_backend.exception.ResourceNotFoundException;
import com.eyram.shopping_backend.model.Category;
import com.eyram.shopping_backend.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CategoryService implements  ICategoryService{
    private final CategoryRepository categoryRepository;

    @Override
    public Category getCategoryById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Category not found !"));
    }

    @Override
    public Category getCategoryByName(String name) {
        return categoryRepository.findByName(name);
    }

    @Override
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public Category addCategory(Category category) {
        return Optional.of(category).filter(c->categoryRepository.existsByName(c.getName()))
                .map(categoryRepository::save)
                .orElseThrow(()->new AlreadyExistsException(category.getName()+ " already exists"));
    }
    @Override
    public Category updateCategory(Category category, Long id) {
      return categoryRepository.findById(id).map((existiongCategory)-> {
          existiongCategory.setName(category.getName());
          return categoryRepository.save(existiongCategory);

      }).orElseThrow(()-> new ResourceNotFoundException("Category not found"));
    }

    @Override
    public void deleteCategory(Long id) {
 categoryRepository.findById(id).ifPresentOrElse(categoryRepository::delete,()->{
    throw new ResourceNotFoundException("Category not found!");
});
    }
}
