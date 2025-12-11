package com.mustafayoruk.blog_api.mapper;

import java.util.List;

import org.mapstruct.Mapper;

import com.mustafayoruk.blog_api.dto.DtoPost;
import com.mustafayoruk.blog_api.entity.Post;

@Mapper(componentModel = "spring", uses = {CategoryMapper.class})
public interface PostMapper  {
	
	

	    DtoPost toDto(Post entity);

	    Post toEntity(DtoPost dto);

	    List<DtoPost> toDtoList(List<Post> entities);
	 

}
