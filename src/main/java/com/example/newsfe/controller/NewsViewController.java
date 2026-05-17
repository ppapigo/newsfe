package com.example.newsfe.controller;

import com.example.newsfe.dto.ArticleDTO;
import com.example.newsfe.dto.ArticleResponse;
import com.example.newsfe.dto.CategoryDTO;
import com.example.newsfe.dto.CategoryResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Objects;

@Controller
@RequiredArgsConstructor
public class NewsViewController {
    private final RestClient newsRestClient;

    @GetMapping({"/", "/top-headlines"})
    public String topHeadlines(
            @RequestParam(required = false, name="category",defaultValue = "business") String categoryName,
            Model model
    ){

        ArticleResponse response = newsRestClient.get()
                        .uri(uriBuilder ->uriBuilder.path("/")
                .queryParam("category", categoryName)
                .build())
                .retrieve()
                .body(ArticleResponse.class);



        CategoryResponse categoryResponse = newsRestClient.get()
                .uri(uriBuilder->uriBuilder.path("/categories").build())
                .retrieve()
                .body(CategoryResponse.class);

        List<ArticleDTO> articles = Objects.requireNonNull(response).getArticles();
        List<CategoryDTO> categories = Objects.requireNonNull(categoryResponse).getCategories();

        model.addAttribute("title","뉴스서비스");
        model.addAttribute("articles",articles);
        model.addAttribute("categories",categories);
        //model.addAttribute("selected",categoryName);
        return "news";
    }
}
