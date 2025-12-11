package com.mustafayoruk.blog_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mustafayoruk.blog_api.entity.Post;

@Repository
public interface IPostRepository extends JpaRepository<Post, Integer>{

}
