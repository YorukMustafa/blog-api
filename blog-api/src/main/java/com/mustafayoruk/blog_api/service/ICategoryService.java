package com.mustafayoruk.blog_api.service;

import com.mustafayoruk.blog_api.dto.DtoCategory;
import com.mustafayoruk.blog_api.entity.Category;

import java.util.List;

public interface ICategoryService {

    DtoCategory saveCategory(DtoCategory dto);
    DtoCategory getCategory(Integer id);
    List<DtoCategory> getAllCategories();
    DtoCategory updateCategory(Integer id, DtoCategory dto);
    void deleteCategory(Integer id);
}

