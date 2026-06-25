package com.example.demo.controller;

import com.example.demo.dao.ArticleRepository;
import com.example.demo.model.Article;
import com.example.demo.openfeign.DepotRestClient;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@AllArgsConstructor
public class ArticleRestController {

    private DepotRestClient depotRestClient;
    private ArticleRepository articleRepository;


    @GetMapping("/articles")
    public List<Article> getArticles(){
        List<Article> articles = articleRepository.findAll();
        articles.forEach(a->a.setDepot(depotRestClient.getDepot(a.getDepotId())));
        return articles;
    }

    @GetMapping("/articles/{id}")
    public Article getArticle(@PathVariable("id") long id){
        Article article = articleRepository.findById(id).orElse(null);
         article.setDepot(depotRestClient.getDepot(article.getDepotId()));
        return article;
    }

    @PostMapping("/articles")
    public Article addArticle(@RequestBody Article article){
        return articleRepository.save(article);
    }
}
