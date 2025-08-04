package com.bs.boot.boottest.rest.controller;

import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@RestController
@RequestMapping("/news")
public class NewsAPI {
    @GetMapping
    public ResponseEntity<Map> news(String param){
        System.out.println(param);
        String category = param.equals("all")?"":"&category="+param;
        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<Map> news = restTemplate
                .exchange("https://newsapi.org/v2/top-headlines?country=us&apikey=44cc80dff8f94ae9a7bfa042aef62c58"+category,
                HttpMethod.GET,null,Map.class);

        return news;


    }
}
