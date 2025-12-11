package com.mustafayoruk.blog_api.mapper;

import java.util.List;

import org.mapstruct.Mapper;

import com.mustafayoruk.blog_api.dto.DtoCategory;
import com.mustafayoruk.blog_api.entity.Category;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
			    DtoCategory toDto(Category entity);

	    Category toEntity(DtoCategory dto);

	    List<DtoCategory> toDtoList(List<Category> entities);	
}
