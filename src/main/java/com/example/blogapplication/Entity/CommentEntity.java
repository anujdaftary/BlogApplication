package com.example.blogapplication.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;

@Entity(name = "comment")
public class CommentEntity extends BaseEntity{
    @Column(name="title", length = 100, nullable = false)
    String title;
    @Column(length=1000)
    String body;

    @ManyToOne
    ArticleEntity article;
    @ManyToOne
    UserEntity author;
}
