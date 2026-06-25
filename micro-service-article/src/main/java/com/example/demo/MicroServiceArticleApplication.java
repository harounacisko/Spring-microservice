package com.example.demo;

import com.example.demo.dao.ArticleRepository;
import com.example.demo.model.Article;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

@EnableFeignClients
@SpringBootApplication
public class MicroServiceArticleApplication {

    public static void main(String[] args) {
        SpringApplication.run(MicroServiceArticleApplication.class, args);
    }

    @Bean
    ApplicationRunner start(ArticleRepository articleRepository){
        return args ->{
            articleRepository.save(new Article("Paracétamol", 43.98f,1L));
            articleRepository.save(new Article("Aspirine", 23.98f,2L));
        };
    }
}
