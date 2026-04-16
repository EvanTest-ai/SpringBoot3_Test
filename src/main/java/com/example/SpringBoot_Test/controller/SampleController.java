package com.example.SpringBoot_Test.controller;

import com.example.SpringBoot_Test.dto.SampleRequest;
import com.example.SpringBoot_Test.dto.SampleResponse;
import com.example.SpringBoot_Test.service.SampleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/samples")
@RequiredArgsConstructor
public class SampleController {

    private final SampleService sampleService;

    // GET /api/samples
    @GetMapping
    public ResponseEntity<List<SampleResponse>> findAll() {
        return ResponseEntity.ok(sampleService.findAll());
    }

    // GET /api/samples/{id}
    @GetMapping("/{id}")
    public ResponseEntity<SampleResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(sampleService.findById(id));
    }

    // POST /api/samples
    @PostMapping
    public ResponseEntity<SampleResponse> create(@Valid @RequestBody SampleRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(sampleService.create(request));
    }

    // PUT /api/samples/{id}
    @PutMapping("/{id}")
    public ResponseEntity<SampleResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody SampleRequest request) {
        return ResponseEntity.ok(sampleService.update(id, request));
    }

    // DELETE /api/samples/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        sampleService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
