package org.yearup.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.RequestMappingInfo;
import org.yearup.models.Category;
import org.yearup.models.Product;
import org.yearup.service.CategoryService;
import org.yearup.service.ProductService;

import java.util.List;

@RestController
@RequestMapping("/categories")
@CrossOrigin

public class CategoriesController
{
    private CategoryService categoryService;
    private ProductService productService;



    @Autowired
    public CategoriesController(CategoryService categoryService, ProductService productService)
    {
        this.categoryService = categoryService;
        this.productService = productService;
    }
    @GetMapping

    public List<Category> getAll()
    {

        return categoryService.getAllCategories();
    }
    @GetMapping("/{id}")


    public Category getById(@PathVariable int id)
    {

        return categoryService.getById(id);
    }

    // https://localhost:8080/categories/1/products
    @GetMapping("{categoryId}/products")
    public List<Product> getProductsById(@PathVariable int categoryId)
    {

        return productService.listByCategoryId(categoryId);
    }
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")


    public ResponseEntity<Category> addCategory(@RequestBody Category category)
    {
        Category created = categoryService.create(category);

        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")

    public Category updateCategory(@PathVariable int id, @RequestBody Category category)
    {

        return categoryService.update(id,category);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")



    public ResponseEntity<Void> deleteCategory(@PathVariable int id)
    {
        // delete the category by id and return status 204 No Content
        return ResponseEntity.noContent().build();
    }
}
