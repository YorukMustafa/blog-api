package com.mustafayoruk.blog_api.controller;

import com.mustafayoruk.blog_api.dto.DtoCategory;
import com.mustafayoruk.blog_api.service.ICategoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final ICategoryService categoryService;

    public CategoryController(ICategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping
    public DtoCategory saveCategory(@RequestBody DtoCategory dto) {
        return categoryService.saveCategory(dto);
    }

    @GetMapping("/{id}")
    public DtoCategory getCategory(@PathVariable Integer id) {
        return categoryService.getCategory(id);
    }

    @GetMapping
    public List<DtoCategory> getAllCategories() {
        return categoryService.getAllCategories();
    }

    @PutMapping("/{id}")
    public DtoCategory updateCategory(@PathVariable Integer id,
                                      @RequestBody DtoCategory dto) {
        return categoryService.updateCategory(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deleteCategory(@PathVariable Integer id) {
        categoryService.deleteCategory(id);
    }
}

