package com.example.demo;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity // "스프링 부트야, 이 클래스 모양대로 H2 DB에 테이블을 만들어줘!"
@Getter // "Lombok아, 귀찮은 Getter 메서드 좀 다 자동으로 만들어줘!"
@NoArgsConstructor // "매개변수 없는 기본 생성자도 알아서 만들어줘!"
public class Url {

    @Id // 이 테이블의 고유 번호(Primary Key)
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 번호(ID)는 1, 2, 3... 알아서 1씩 늘려줘!
    private Long id;

    @Column(nullable = false, length = 1000) // 비어있으면 안 되고, 긴 주소를 위해 길이는 넉넉하게!
    private String originalUrl; // 원본 주소

    @Column(nullable = false, unique = true) // 비어있으면 안 되고, 남들과 똑같은 키가 나오면 안 돼!
    private String shortKey; // 단축된 8자리 문자열

    // 나중에 데이터를 저장할 때 편하게 쓰려고 만든 생성자
    public Url(String originalUrl, String shortKey) {
        this.originalUrl = originalUrl;
        this.shortKey = shortKey;
    }
}