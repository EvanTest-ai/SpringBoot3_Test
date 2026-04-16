package com.example.SpringBoot_Test.service.impl;

import com.example.SpringBoot_Test.dto.Test001Request;
import com.example.SpringBoot_Test.dto.Test001Response;
import com.example.SpringBoot_Test.model.Test001Entity;
import com.example.SpringBoot_Test.repository.Test001Repository;
import com.example.SpringBoot_Test.service.Test001Service;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class Test001ServiceImpl implements Test001Service {

    private final Test001Repository test001Repository;

    @Override
    public Test001Response submit(Test001Request request) {

        // ── 建立 Entity 並存入 DB ─────────────────────────────────────────────
        Test001Entity entity = Test001Entity.builder()
                .name(request.getName())
                .email(request.getEmail())
                .message(request.getMessage())
                .createdAt(LocalDateTime.now())
                .build();

        Test001Entity saved = test001Repository.save(entity);

        // ── Log ───────────────────────────────────────────────────────────────
        log.info("===== Test001 已存入 DB =====");
        log.info("ID      : {}", saved.getId());
        log.info("name    : {}", saved.getName());
        log.info("email   : {}", saved.getEmail());
        log.info("message : {}", saved.getMessage());
        log.info("============================");

        // ── 回傳結果 ──────────────────────────────────────────────────────────
        return Test001Response.builder()
                .id(saved.getId())
                .status("SUCCESS")
                .receivedName(saved.getName())
                .receivedEmail(saved.getEmail())
                .receivedMessage(saved.getMessage())
                .processedAt(saved.getCreatedAt())
                .build();
    }
}
