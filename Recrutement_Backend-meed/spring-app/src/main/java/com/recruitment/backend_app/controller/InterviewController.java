package com.recruitment.backend_app.controller;

import com.recruitment.backend_app.dto.InterviewDto.*;
import com.recruitment.backend_app.service.InterviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/interviews")
@RequiredArgsConstructor
public class InterviewController {

    private final InterviewService interviewService;

    @PostMapping
    public ResponseEntity<Response> scheduleInterview(
            @RequestBody ScheduleRequest request,
            @RequestHeader("X-User-Id") Long recruiterId) {
        return ResponseEntity.ok(interviewService.scheduleInterview(request, recruiterId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Response> getInterview(@PathVariable Long id) {
        return ResponseEntity.ok(interviewService.getInterview(id));
    }

    @GetMapping("/applicant/{applicantId}")
    public ResponseEntity<List<Response>> getApplicantInterviews(@PathVariable Long applicantId) {
        return ResponseEntity.ok(interviewService.getApplicantInterviews(applicantId));
    }

    @GetMapping("/recruiter/{recruiterId}")
    public ResponseEntity<List<Response>> getRecruiterInterviews(@PathVariable Long recruiterId) {
        return ResponseEntity.ok(interviewService.getRecruiterInterviews(recruiterId));
    }

    @GetMapping("/upcoming")
    public ResponseEntity<List<Response>> getUpcomingInterviews(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime to) {
        return ResponseEntity.ok(interviewService.getUpcomingInterviews(from, to));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Response> updateInterview(
            @PathVariable Long id,
            @RequestBody UpdateRequest request,
            @RequestHeader("X-User-Id") Long recruiterId) {
        return ResponseEntity.ok(interviewService.updateInterview(id, request, recruiterId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancelInterview(
            @PathVariable Long id,
            @RequestHeader("X-User-Id") Long recruiterId) {
        interviewService.cancelInterview(id, recruiterId);
        return ResponseEntity.noContent().build();
    }
}
