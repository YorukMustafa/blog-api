package com.mustafayoruk.blog_api.mapper;

import com.mustafayoruk.blog_api.dto.DtoPost;
import com.mustafayoruk.blog_api.entity.Post;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-11T12:34:47+0300",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.41.0.v20250213-1140, environment: Java 21.0.6 (Eclipse Adoptium)"
)
@Component
public class PostMapperImpl implements PostMapper {

    @Autowired
    private CategoryMapper categoryMapper;

    @Override
    public DtoPost toDto(Post entity) {
        if ( entity == null ) {
            return null;
        }

        DtoPost dtoPost = new DtoPost();

        dtoPost.setCategory( categoryMapper.toDto( entity.getCategory() ) );
        dtoPost.setContent( entity.getContent() );
        dtoPost.setId( entity.getId() );
        dtoPost.setTitle( entity.getTitle() );

        return dtoPost;
    }

    @Override
    public Post toEntity(DtoPost dto) {
        if ( dto == null ) {
            return null;
        }

        Post post = new Post();

        post.setCategory( categoryMapper.toEntity( dto.getCategory() ) );
        post.setContent( dto.getContent() );
        post.setId( dto.getId() );
        post.setTitle( dto.getTitle() );

        return post;
    }

    @Override
    public List<DtoPost> toDtoList(List<Post> entities) {
        if ( entities == null ) {
            return null;
        }

        List<DtoPost> list = new ArrayList<DtoPost>( entities.size() );
        for ( Post post : entities ) {
            list.add( toDto( post ) );
        }

        return list;
    }
}
