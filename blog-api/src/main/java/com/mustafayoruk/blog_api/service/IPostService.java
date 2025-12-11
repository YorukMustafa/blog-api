package com.mustafayoruk.blog_api.service;

import com.mustafayoruk.blog_api.dto.DtoPost;
import com.mustafayoruk.blog_api.entity.Post;

import java.util.List;

public interface IPostService {

    DtoPost savePost(DtoPost dto);
    DtoPost getPost(Integer id);
    List<DtoPost> getAllPosts();
    DtoPost updatePost(Integer id, DtoPost dto);
    void deletePost(Integer id);
}
