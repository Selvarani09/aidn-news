package com.healthcare.aidn_news.controller;

import com.healthcare.aidn_news.dto.NewsRequest;
import com.healthcare.aidn_news.dto.NewsResponse;
import com.healthcare.aidn_news.service.NewsScoreService;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/news")
public class NewsController {
    private final NewsScoreService newsScoreService;

    public NewsController(NewsScoreService newsScoreService) {
        this.newsScoreService = newsScoreService;
    }

    @PostMapping("/calculate")
    public NewsResponse calculate(@RequestBody NewsRequest request) {
        return new NewsResponse(newsScoreService.calculate(request.getMeasurements()));
    }
}
