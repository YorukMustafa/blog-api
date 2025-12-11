package com.mustafayoruk.blog_api.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mustafayoruk.blog_api.dto.DtoCategory;
import com.mustafayoruk.blog_api.entity.Category;
import com.mustafayoruk.blog_api.mapper.CategoryMapper;
import com.mustafayoruk.blog_api.repository.ICategoryRepository;
import com.mustafayoruk.blog_api.service.ICategoryService;

@Service
public class CategoryService implements ICategoryService {

    private final ICategoryRepository categoryRepo;
    private final CategoryMapper mapper;

    public CategoryService(ICategoryRepository categoryRepo, CategoryMapper mapper) {
        this.categoryRepo = categoryRepo;
        this.mapper = mapper;
    }

    @Override
    public DtoCategory saveCategory(DtoCategory dto) {
        Category entity = mapper.toEntity(dto);
        return mapper.toDto(categoryRepo.save(entity));
    }

    @Override
    public DtoCategory getCategory(Integer id) {
        return categoryRepo.findById(id)
                .map(mapper::toDto)
                .orElse(null);
    }

    @Override
    public List<DtoCategory> getAllCategories() {
        return mapper.toDtoList(categoryRepo.findAll());
    }

    @Override
    public DtoCategory updateCategory(Integer id, DtoCategory dto) {
        Category existing = categoryRepo.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setName(dto.getName());
        existing.setDescription(dto.getDescription());

        return mapper.toDto(categoryRepo.save(existing));
    }

    @Override
    public void deleteCategory(Integer id) {
        categoryRepo.deleteById(id);
    }
}
