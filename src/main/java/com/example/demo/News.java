package com.example.demo;

import jakarta.persistence.*;

@Entity
@Table(name = "NEWS")
public class News {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "news_gen")
    @SequenceGenerator(name = "news_gen", sequenceName = "news_seq", allocationSize = 1)
    private Long id;

    private String title;
    private String content;

    public News() {}

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}