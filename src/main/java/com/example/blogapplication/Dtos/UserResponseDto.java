package com.example.blogapplication.Dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserResponseDto {
   private Integer id;
   private String email;
   private String username;
   private String bio;
   private String image;
   private String token;
}
