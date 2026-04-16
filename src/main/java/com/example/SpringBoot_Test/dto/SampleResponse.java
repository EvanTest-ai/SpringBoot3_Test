package com.example.SpringBoot_Test.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class SampleResponse {

    private Long id;
    private String name;
    private String description;
    private LocalDateTime createdAt;
}
