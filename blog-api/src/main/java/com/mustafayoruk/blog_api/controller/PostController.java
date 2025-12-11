package com.mustafayoruk.blog_api.controller;

import com.mustafayoruk.blog_api.dto.DtoPost;
import com.mustafayoruk.blog_api.service.IPostService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    private final IPostService postService;

    public PostController(IPostService postService) {
        this.postService = postService;
    }

    @PostMapping
    public DtoPost savePost(@RequestBody DtoPost dto) {
        return postService.savePost(dto);
    }

    @GetMapping("/{id}")
    public DtoPost getPost(@PathVariable Integer id) {
        return postService.getPost(id);
    }

    @GetMapping
    public List<DtoPost> getAllPosts() {
        return postService.getAllPosts();
    }

    @PutMapping("/{id}")
    public DtoPost updatePost(@PathVariable Integer id,
                              @RequestBody DtoPost dto) {
        return postService.updatePost(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deletePost(@PathVariable Integer id) {
        postService.deletePost(id);
    }
}
