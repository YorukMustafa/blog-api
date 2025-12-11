package com.mustafayoruk.blog_api.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mustafayoruk.blog_api.entity.Category;

@Repository
public interface ICategoryRepository extends JpaRepository<Category, Integer> {

}
