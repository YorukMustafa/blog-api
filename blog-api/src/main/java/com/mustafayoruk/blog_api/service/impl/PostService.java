package com.mustafayoruk.blog_api.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mustafayoruk.blog_api.dto.DtoPost;
import com.mustafayoruk.blog_api.entity.Category;
import com.mustafayoruk.blog_api.entity.Post;
import com.mustafayoruk.blog_api.mapper.PostMapper;
import com.mustafayoruk.blog_api.repository.ICategoryRepository;
import com.mustafayoruk.blog_api.repository.IPostRepository;
import com.mustafayoruk.blog_api.service.IPostService;

@Service
public class PostService implements IPostService {

    private final IPostRepository postRepo;
    private final ICategoryRepository categoryRepo;
    private final PostMapper mapper;

    public PostService(IPostRepository postRepo, 
                       ICategoryRepository categoryRepo,
                       PostMapper mapper) {
        this.postRepo = postRepo;
        this.categoryRepo = categoryRepo;
        this.mapper = mapper;
    }

    @Override
    public DtoPost savePost(DtoPost dto) {
        Post entity = mapper.toEntity(dto);

        if (dto.getCategory() != null) {
            Category cat = categoryRepo.findById(dto.getCategory().getId())
                    .orElse(null);
            entity.setCategory(cat);
        }

        return mapper.toDto(postRepo.save(entity));
    }

    @Override
    public DtoPost getPost(Integer id) {
        return postRepo.findById(id)
                .map(mapper::toDto)
                .orElse(null);
    }

    @Override
    public List<DtoPost> getAllPosts() {
        return mapper.toDtoList(postRepo.findAll());
    }

    @Override
    public DtoPost updatePost(Integer id, DtoPost dto) {
        Post existing = postRepo.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setTitle(dto.getTitle());
        existing.setContent(dto.getContent());

        if (dto.getCategory() != null) {
            Category cat = categoryRepo.findById(dto.getCategory().getId())
                    .orElse(null);
            existing.setCategory(cat);
        }

        return mapper.toDto(postRepo.save(existing));
    }

    @Override
    public void deletePost(Integer id) {
        postRepo.deleteById(id);
    }
}

