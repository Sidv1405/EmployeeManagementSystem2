package com.sidv.ems2.service;

import com.sidv.ems2.dto.request.performance_review.CreatePerformanceReviewRequest;
import com.sidv.ems2.dto.response.performance_review.PerformanceReviewResponse;

import java.util.List;
import java.util.UUID;

public interface PerformanceReviewService {
    PerformanceReviewResponse addReview(UUID employeeId, CreatePerformanceReviewRequest request);

    List<PerformanceReviewResponse> getReviewsByEmployee(UUID employeeId);

    void deleteReview(UUID reviewId);
}
