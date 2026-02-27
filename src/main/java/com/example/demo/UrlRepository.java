package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;

// JpaRepository<어떤 데이터를 다룰래?, 그 데이터의 ID 타입은 뭐야?>
public interface UrlRepository extends JpaRepository<Url, Long> {

    // "단축키(shortKey)를 주면, 그에 맞는 원본 URL 데이터를 DB에서 찾아줘!"라는 마법의 명령어
    Url findByShortKey(String shortKey);
}