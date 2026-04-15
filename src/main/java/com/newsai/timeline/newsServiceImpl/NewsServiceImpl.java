package com.newsai.timeline.newsServiceImpl;

import com.newsai.timeline.newsDTO.ArticleDTO;
import com.newsai.timeline.newsService.NewsService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.LinkedList;
import java.util.List;

@Service
public class NewsServiceImpl implements NewsService {
    @Override
    public List<ArticleDTO> fetchNews(String query) {
        List<ArticleDTO> ls = new LinkedList<>();
        ArticleDTO arc1 = ArticleDTO.builder().
                title("iran war").
                author("Shubham").
                content("IRAN amd us on war").
                publishedAt(LocalDateTime.now().toString()).
                url("abc.com").
                build();
        ls.add(arc1);
        return ls;
    }
}
