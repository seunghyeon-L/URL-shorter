package com.example.demo;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController // "스프링 부트야, 이 클래스가 화면이 아니라 데이터(JSON)를 주고받는 창구 직원이야!"
@RequiredArgsConstructor
public class UrlController {

    private final UrlService urlService; // 우리가 아까 만든 두뇌(Service)를 불러옵니다.

    // 🚀 프론트엔드와 약속한 바로 그 주소!
    @PostMapping("/api/urls")
    public UrlResponse createShortUrl(@RequestBody UrlRequest request) {

        // 1. Service(두뇌)에게 원본 주소를 넘겨주고, 단축키(shortKey)를 만들어오라고 시킵니다.
        String shortKey = urlService.shortenUrl(request.getOriginalUrl());

        // 2. 완성된 전체 짧은 주소를 조립합니다. (내 로컬 서버 주소 + 단축키)
        String shortUrl = "http://localhost:8080/" + shortKey;

        // 3. 약속했던 성공 응답(Response) 상자에 담아서 프론트엔드에게 짠! 하고 돌려줍니다.
        return new UrlResponse(true, shortKey, shortUrl);
    }
}