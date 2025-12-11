package com.mustafayoruk.blog_api.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DtoCategory {
    
   
    private Integer id; 
    
    
    private String name; 
    private String description; 
}