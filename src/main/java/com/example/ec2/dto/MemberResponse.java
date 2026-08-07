package com.example.ec2.dto;

import lombok.Getter;

@Getter
public class MemberResponse {
    private Long id;
    private final String name;
    private final int age;
    private final String mbti;

    public MemberResponse(Long id, String name, int age, String mbti) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.mbti = mbti;
    }
}
