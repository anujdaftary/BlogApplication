package com.example.blogapplication.Dtos;

import com.example.blogapplication.Entity.UserEntity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class CreateArticleDto {
  private String slug;
  private String title;
  private String body;
  private UserEntity author;
}
