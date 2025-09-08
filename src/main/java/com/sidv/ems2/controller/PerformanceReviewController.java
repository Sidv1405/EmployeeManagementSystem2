package com.sidv.ems2.controller;

import com.sidv.ems2.dto.request.performance_review.CreatePerformanceReviewRequest;
import com.sidv.ems2.dto.response.performance_review.PerformanceReviewResponse;
import com.sidv.ems2.service.PerformanceReviewService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class PerformanceReviewController {

    private final PerformanceReviewService reviewService;

    public PerformanceReviewController(PerformanceReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @PostMapping("/employees/{employeeId}/reviews")
    public ResponseEntity<PerformanceReviewResponse> addReview(@PathVariable UUID employeeId, @Valid @RequestBody CreatePerformanceReviewRequest request) {
        PerformanceReviewResponse response = reviewService.addReview(employeeId, request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/employees/{employeeId}/reviews")
    public ResponseEntity<List<PerformanceReviewResponse>> getReviewsByEmployee(@PathVariable UUID employeeId) {
        List<PerformanceReviewResponse> reviews = reviewService.getReviewsByEmployee(employeeId);
        return ResponseEntity.ok(reviews);
    }

    @DeleteMapping("/reviews/{reviewId}")
    public ResponseEntity<Void> deleteReview(@PathVariable UUID reviewId) {
        reviewService.deleteReview(reviewId);
        return ResponseEntity.noContent().build();
    }
}
