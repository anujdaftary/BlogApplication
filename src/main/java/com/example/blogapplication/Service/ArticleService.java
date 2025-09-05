package com.example.blogapplication.Service;

import com.example.blogapplication.Dtos.ArticleResponseDto;
import com.example.blogapplication.Dtos.CreateArticleDto;
import com.example.blogapplication.Entity.ArticleEntity;
import com.example.blogapplication.Repository.ArticleRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
public class ArticleService {
    private final ArticleRepository articleRepository;
    private final ModelMapper modelMapper;

    public ArticleService(ArticleRepository articleRepository, ModelMapper modelMapper) {
        this.articleRepository = articleRepository;
        this.modelMapper = modelMapper;
    }

    public ArticleResponseDto createArticle(CreateArticleDto createArticleDTO) {
        var newArticle = modelMapper.map(createArticleDTO, ArticleEntity.class);
        var savedArticle = articleRepository.save(newArticle);
        var articleResponseDto = modelMapper.map(savedArticle,ArticleResponseDto.class);
        return articleResponseDto;
    }
}
