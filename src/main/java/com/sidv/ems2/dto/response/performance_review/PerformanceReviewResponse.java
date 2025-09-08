package com.sidv.ems2.dto.response.performance_review;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class PerformanceReviewResponse {
    private UUID id;
    private String reviewerEmail;
    private String feedback;
    private int rating;
    private LocalDateTime createdAt;
}
