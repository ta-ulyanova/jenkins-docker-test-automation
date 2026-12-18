package com.shawarma.config;

import lombok.Getter;

@Getter
public enum Environments {
    TEST("https://shawarma.threadqa.ru"),
    PROD("https://prod.shawarma.threadqa.ru");

    private final String baseUrl;

    Environments(String baseUrl) {
        this.baseUrl = baseUrl;
    }

}
