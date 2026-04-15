package com.newsai.timeline.External.modelEntity;

import lombok.Data;

@Data
public class NewsApiArticle {
    private NewsApiSource source;
    private String author;
    private String title;
    private String description;
    private String url;
    private String publishedAt;
    private String content;
}
