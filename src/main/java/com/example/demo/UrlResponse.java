package com.example.demo;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor // "Lombok아, 3개 데이터를 한 번에 꽉 채워 넣는 생성자를 만들어 줘!"
public class UrlResponse {
    private boolean success;
    private String shortKey;
    private String shortUrl;
}