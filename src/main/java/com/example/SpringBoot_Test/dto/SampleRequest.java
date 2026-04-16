package com.example.SpringBoot_Test.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Data
public class SampleRequest {

    @NotBlank(message = "名稱不可為空")
    @Size(max = 100, message = "名稱不可超過 100 字")
    private String name;

    @Size(max = 500, message = "描述不可超過 500 字")
    private String description;
}
