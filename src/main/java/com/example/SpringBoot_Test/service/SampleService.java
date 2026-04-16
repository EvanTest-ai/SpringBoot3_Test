package com.example.SpringBoot_Test.service;

import com.example.SpringBoot_Test.dto.SampleRequest;
import com.example.SpringBoot_Test.dto.SampleResponse;

import java.util.List;

public interface SampleService {

    List<SampleResponse> findAll();

    SampleResponse findById(Long id);

    SampleResponse create(SampleRequest request);

    SampleResponse update(Long id, SampleRequest request);

    void delete(Long id);
}
