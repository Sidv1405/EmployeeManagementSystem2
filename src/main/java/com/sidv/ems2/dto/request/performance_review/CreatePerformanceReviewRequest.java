package com.sidv.ems2.dto.request.performance_review;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class CreatePerformanceReviewRequest {
    @NotBlank
    @Email
    private String reviewerEmail;

    @NotBlank
    @Size(min = 1, max = 2000)
    private String feedback;

    @NotNull
    @Min(1)
    @Max(5)
    private Integer rating;
}
