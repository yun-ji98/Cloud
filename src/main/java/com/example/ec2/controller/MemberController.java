package com.example.ec2.controller;

import com.example.ec2.dto.MemberRequest;
import com.example.ec2.dto.MemberResponse;
import com.example.ec2.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.ec2.entity.Member;

@Slf4j
@RestController
@RequiredArgsConstructor
public class MemberController {

    private final MemberRepository memberRepository;

    @PostMapping("/api/members")
    public ResponseEntity<MemberResponse> saveMember(
            @RequestBody MemberRequest request
    ) {
        log.info("[API - LOG] 생성 요청: name={}, age={}, mbti={}",
                request.getName(), request.getAge(), request.getMbti());

        Member member = new Member(
                request.getName(),
                request.getAge(),
                request.getMbti()
        );

        Member savedMember = memberRepository.save(member);

        log.info("[API - LOG] 생성 완료: id={}", savedMember.getId());

        MemberResponse response = new MemberResponse(
                savedMember.getId(),
                savedMember.getName(),
                savedMember.getAge(),
                savedMember.getMbti()
        );

        return ResponseEntity.ok(response);
    }


    @GetMapping("/api/members/{id}")
    public ResponseEntity<MemberResponse> getMembers(
            @PathVariable Long id
    ) {
        log.info("[API - LOG] 조회 요청: id={}", id);

        Member member = memberRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("회원을 찾을 수 없습니다."));

        log.info("[API - LOG] 조회 성공: id={}", member.getId());

        MemberResponse response = new MemberResponse(
                member.getId(),
                member.getName(),
                member.getAge(),
                member.getMbti()
        );

        return ResponseEntity.ok(response);
    }

}
