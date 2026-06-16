package com.healthcare.aidn_news.dto;

public class NewsResponse {
    private Integer score;

    public NewsResponse(Integer score) {
        this.score = score;
    }

    public Integer getScore() {
        return score;
    }
}
