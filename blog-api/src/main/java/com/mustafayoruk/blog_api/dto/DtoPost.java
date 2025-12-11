package com.mustafayoruk.blog_api.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DtoPost {
    
   
    private Integer id; 
    
    
    private String title;
    private String content;
    
    
     private DtoCategory category; 
    
 
}