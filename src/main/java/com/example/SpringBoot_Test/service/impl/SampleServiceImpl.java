package com.example.SpringBoot_Test.service.impl;

import com.example.SpringBoot_Test.dto.SampleRequest;
import com.example.SpringBoot_Test.dto.SampleResponse;
import com.example.SpringBoot_Test.model.Sample;
import com.example.SpringBoot_Test.repository.SampleRepository;
import com.example.SpringBoot_Test.service.SampleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SampleServiceImpl implements SampleService {

    private final SampleRepository sampleRepository;

    @Override
    public List<SampleResponse> findAll() {
        return sampleRepository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public SampleResponse findById(Long id) {
        Sample sample = sampleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("找不到 ID：" + id));
        return toResponse(sample);
    }

    @Override
    public SampleResponse create(SampleRequest request) {
        Sample sample = Sample.builder()
                .name(request.getName())
                .description(request.getDescription())
                .createdAt(LocalDateTime.now())
                .build();
        return toResponse(sampleRepository.save(sample));
    }

    @Override
    public SampleResponse update(Long id, SampleRequest request) {
        Sample sample = sampleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("找不到 ID：" + id));
        sample.setName(request.getName());
        sample.setDescription(request.getDescription());
        return toResponse(sampleRepository.save(sample));
    }

    @Override
    public void delete(Long id) {
        if (!sampleRepository.existsById(id)) {
            throw new RuntimeException("找不到 ID：" + id);
        }
        sampleRepository.deleteById(id);
    }

    // ── 轉換 Entity → Response DTO ────────────────────────────────────────────
    private SampleResponse toResponse(Sample sample) {
        return SampleResponse.builder()
                .id(sample.getId())
                .name(sample.getName())
                .description(sample.getDescription())
                .createdAt(sample.getCreatedAt())
                .build();
    }
}
