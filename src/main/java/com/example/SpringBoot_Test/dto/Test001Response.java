package com.example.SpringBoot_Test.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class Test001Response {

    private Long id;               // DB 自動產生的主鍵
    private String status;
    private String receivedName;
    private String receivedEmail;
    private String receivedMessage;
    private LocalDateTime processedAt;
}
