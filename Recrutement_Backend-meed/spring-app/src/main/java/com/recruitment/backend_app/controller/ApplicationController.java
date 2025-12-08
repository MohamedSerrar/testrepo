package com.recruitment.backend_app.controller;

import com.recruitment.backend_app.dto.ApplicationDto.*;
import com.recruitment.backend_app.service.ApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/applications")
@RequiredArgsConstructor
public class ApplicationController {

    private final ApplicationService applicationService;

    @PostMapping
    public ResponseEntity<Response> apply(
            @RequestBody ApplyRequest request,
            @RequestHeader("X-User-Id") Long applicantId) {
        return ResponseEntity.ok(applicationService.apply(request, applicantId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Response> getApplication(@PathVariable Long id) {
        return ResponseEntity.ok(applicationService.getApplication(id));
    }

    @GetMapping("/applicant/{applicantId}")
    public ResponseEntity<Page<Response>> getApplicantApplications(
            @PathVariable Long applicantId,
            Pageable pageable) {
        return ResponseEntity.ok(applicationService.getApplicantApplications(applicantId, pageable));
    }

    @GetMapping("/job/{jobId}")
    public ResponseEntity<Page<Response>> getJobApplications(
            @PathVariable Long jobId,
            Pageable pageable) {
        return ResponseEntity.ok(applicationService.getJobApplications(jobId, pageable));
    }

    @GetMapping("/recruiter/{recruiterId}")
    public ResponseEntity<Page<Response>> getRecruiterApplications(
            @PathVariable Long recruiterId,
            Pageable pageable) {
        return ResponseEntity.ok(applicationService.getRecruiterApplications(recruiterId, pageable));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Response> updateStatus(
            @PathVariable Long id,
            @RequestBody UpdateStatusRequest request,
            @RequestHeader("X-User-Id") Long recruiterId) {
        return ResponseEntity.ok(applicationService.updateStatus(id, request, recruiterId));
    }

    @DeleteMapping("/{id}/withdraw")
    public ResponseEntity<Void> withdraw(
            @PathVariable Long id,
            @RequestHeader("X-User-Id") Long applicantId) {
        applicationService.withdraw(id, applicantId);
        return ResponseEntity.noContent().build();
    }
}
