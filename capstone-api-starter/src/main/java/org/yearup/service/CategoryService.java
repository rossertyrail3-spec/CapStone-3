package org.yearup.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.yearup.models.Category;
import org.yearup.repository.CategoryRepository;

import java.util.List;

@Service
public class CategoryService
{
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository)
    {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> getAllCategories()
    {

        return categoryRepository.findAll();
    }

    public Category getById(int categoryId)
    {

        return categoryRepository.findById(categoryId).orElse(null);
    }

    public Category create(Category category)
    {

        return categoryRepository.save(category);
    }

    public Category update(int categoryId, Category category)
    {
        category.setCategoryId(categoryId);

        return categoryRepository.save(category);
    }

    public ResponseEntity<Object> delete(int categoryId)
    {
        categoryRepository.deleteById(categoryId);
        return ResponseEntity.noContent().build();

    }
}
