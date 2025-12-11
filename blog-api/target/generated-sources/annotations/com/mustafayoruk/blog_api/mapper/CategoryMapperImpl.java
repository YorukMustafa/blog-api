package com.mustafayoruk.blog_api.mapper;

import com.mustafayoruk.blog_api.dto.DtoCategory;
import com.mustafayoruk.blog_api.entity.Category;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-11T14:07:30+0300",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.41.0.v20250213-1140, environment: Java 21.0.6 (Eclipse Adoptium)"
)
@Component
public class CategoryMapperImpl implements CategoryMapper {

    @Override
    public DtoCategory toDto(Category entity) {
        if ( entity == null ) {
            return null;
        }

        DtoCategory dtoCategory = new DtoCategory();

        dtoCategory.setDescription( entity.getDescription() );
        dtoCategory.setId( entity.getId() );
        dtoCategory.setName( entity.getName() );

        return dtoCategory;
    }

    @Override
    public Category toEntity(DtoCategory dto) {
        if ( dto == null ) {
            return null;
        }

        Category category = new Category();

        category.setDescription( dto.getDescription() );
        category.setId( dto.getId() );
        category.setName( dto.getName() );

        return category;
    }

    @Override
    public List<DtoCategory> toDtoList(List<Category> entities) {
        if ( entities == null ) {
            return null;
        }

        List<DtoCategory> list = new ArrayList<DtoCategory>( entities.size() );
        for ( Category category : entities ) {
            list.add( toDto( category ) );
        }

        return list;
    }
}
