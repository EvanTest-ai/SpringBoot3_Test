package com.example.SpringBoot_Test.controller;

import com.example.SpringBoot_Test.dto.Test001Request;
import com.example.SpringBoot_Test.dto.Test001Response;
import com.example.SpringBoot_Test.service.Test001Service;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@Controller
@RequiredArgsConstructor
public class Test001Controller {

    private final Test001Service test001Service;

    // ── 頁面路由：回傳 JSP 畫面 ───────────────────────────────────────────────
    @GetMapping("/test001")
    public String page() {
        return "test001";   // 對應 /WEB-INF/views/test001.jsp
    }

    // ── JSON API：接收前端 JSON，回傳處理結果 ─────────────────────────────────
    @PostMapping("/api/test001/submit")
    @ResponseBody
    public ResponseEntity<Test001Response> submit(@Valid @RequestBody Test001Request request) {
        return ResponseEntity.ok(test001Service.submit(request));
    }
}
