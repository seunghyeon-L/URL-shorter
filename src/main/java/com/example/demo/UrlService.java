package com.example.demo;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service // "스프링 부트야, 이 클래스가 핵심 비즈니스 로직을 처리하는 두뇌(Service)야!"
@RequiredArgsConstructor // "Lombok아, 밑에 있는 Repository 리모컨을 쓸 수 있게 알아서 연결해 줘!"
public class UrlService {

    // 아까 만든 DB 조작 리모컨을 가져옵니다.
    private final UrlRepository urlRepository;

    // 🚀 진짜 핵심 기능: 원본 주소를 받아 단축키를 만들고 DB에 저장합니다.
    public String shortenUrl(String originalUrl) {

        // 1. 8자리 랜덤 난수(shortKey)를 생성합니다.
        String shortKey = generateRandomKey(8);

        // 2. 원본 주소와 방금 만든 단축키를 묶어서 DB에 넣을 준비(Entity 생성)를 합니다.
        Url newUrl = new Url(originalUrl, shortKey);

        // 3. 리모컨의 save 기능을 이용해 H2 DB에 쏙 집어넣습니다!
        urlRepository.save(newUrl);

        // 4. 프론트엔드에게 돌려주기 위해 방금 만든 단축키를 반환합니다.
        return shortKey;
    }

    // 🎲 무작위 8자리 문자열을 만들어내는 보조 도구(함수)입니다.
    private String generateRandomKey(int length) {
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder keyBuilder = new StringBuilder();
        Random random = new Random();

        for (int i = 0; i < length; i++) {
            // 글자 목록에서 무작위로 하나씩 뽑아서 8글자를 채웁니다.
            keyBuilder.append(characters.charAt(random.nextInt(characters.length())));
        }

        return keyBuilder.toString();
    }
}