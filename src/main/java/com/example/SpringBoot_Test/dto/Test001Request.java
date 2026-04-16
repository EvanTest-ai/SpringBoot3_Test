package com.example.SpringBoot_Test.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class Test001Request {

    @NotBlank(message = "姓名不可為空")
    private String name;

    private String email;

    private String message;
}
