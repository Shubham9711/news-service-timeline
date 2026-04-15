package com.newsai.timeline.newsAPIClient;

import com.newsai.timeline.External.modelEntity.NewsApiArticle;
import com.newsai.timeline.External.modelEntity.NewsApiResponse;
import com.newsai.timeline.newsDTO.ArticleDTO;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class NewsAPIClient {

    private final String apiKey;
    private final RestTemplate restTemplate;

    public NewsAPIClient(RestTemplate restTemplate, @Value("${news.api.key}") String apiKey) {
        this.restTemplate = restTemplate;
        this.apiKey = apiKey;
    }

    public List<ArticleDTO> getArticles(String query){
        String url = String.format("https://newsapi.org", query, apiKey);

        NewsApiResponse response  = restTemplate.getForObject(url, NewsApiResponse.class);

        if (response == null || response.getArticles() == null) {
            return new ArrayList<>();
        }

        return response.getArticles().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    private ArticleDTO mapToDTO(NewsApiArticle external) {
        return ArticleDTO.builder()
                .title(external.getTitle())
                .author(external.getAuthor())
                .description(external.getDescription())
                .url(external.getUrl())
                .publishedAt(external.getPublishedAt())
                .content(external.getContent())
                .sourceName(external.getSource() != null ? external.getSource().getName() : "Unknown")
                .build();
    }
}
