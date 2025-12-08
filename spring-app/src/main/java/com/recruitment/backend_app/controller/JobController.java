package com.recruitment.backend_app.controller;

import com.recruitment.backend_app.dto.JobDto.*;
import com.recruitment.backend_app.service.JobService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
public class JobController {

    private final JobService jobService;

    @PostMapping
    public ResponseEntity<Response> createJob(
            @Valid @RequestBody CreateRequest request,
            @RequestHeader("X-User-Id") Long recruiterId) {
        return ResponseEntity.ok(jobService.createJob(request, recruiterId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Response> getJob(@PathVariable Long id) {
        return ResponseEntity.ok(jobService.getJob(id));
    }

    @GetMapping
    public ResponseEntity<Page<Response>> getOpenJobs(Pageable pageable) {
        return ResponseEntity.ok(jobService.getOpenJobs(pageable));
    }

    @GetMapping("/search")
    public ResponseEntity<Page<Response>> searchJobs(
            @RequestParam String keyword,
            Pageable pageable) {
        return ResponseEntity.ok(jobService.searchJobs(keyword, pageable));
    }

    @GetMapping("/recruiter/{recruiterId}")
    public ResponseEntity<Page<Response>> getRecruiterJobs(
            @PathVariable Long recruiterId,
            Pageable pageable) {
        return ResponseEntity.ok(jobService.getRecruiterJobs(recruiterId, pageable));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Response> updateJob(
            @PathVariable Long id,
            @RequestBody UpdateRequest request,
            @RequestHeader("X-User-Id") Long recruiterId) {
        return ResponseEntity.ok(jobService.updateJob(id, request, recruiterId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJob(
            @PathVariable Long id,
            @RequestHeader("X-User-Id") Long recruiterId) {
        jobService.deleteJob(id, recruiterId);
        return ResponseEntity.noContent().build();
    }
}
