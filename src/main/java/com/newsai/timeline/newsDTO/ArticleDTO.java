package com.newsai.timeline.newsDTOs;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ArticleDTO {

    private String title;
    private String author;
    private String description;
    private String url;
    private String publishedAt;
    private String content;
    private String sourceName;

}
