package com.sidv.ems2.service.impl;

import com.sidv.ems2.dto.request.performance_review.CreatePerformanceReviewRequest;
import com.sidv.ems2.dto.response.performance_review.PerformanceReviewResponse;
import com.sidv.ems2.entity.Employee;
import com.sidv.ems2.entity.PerformanceReview;
import com.sidv.ems2.exception.ResourceNotFoundException;
import com.sidv.ems2.repository.EmployeeRepository;
import com.sidv.ems2.repository.PerformanceReviewRepository;
import com.sidv.ems2.service.PerformanceReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PerformanceReviewServiceImpl implements PerformanceReviewService {

    private final PerformanceReviewRepository reviewRepository;
    private final EmployeeRepository employeeRepository;

    @Override
    @Transactional
    public PerformanceReviewResponse addReview(UUID employeeId, CreatePerformanceReviewRequest request) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + employeeId));

        PerformanceReview review = new PerformanceReview();
        BeanUtils.copyProperties(request, review);
        review.setEmployee(employee);

        PerformanceReview savedReview = reviewRepository.save(review);
        return toResponse(savedReview);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PerformanceReviewResponse> getReviewsByEmployee(UUID employeeId) {
        if (!employeeRepository.existsById(employeeId)) {
            throw new ResourceNotFoundException("Employee not found with id: " + employeeId);
        }
        return reviewRepository.findByEmployeeId(employeeId)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void deleteReview(UUID reviewId) {
        // Nhờ @SQLDelete và @Where, lệnh delete này sẽ trở thành một lệnh UPDATE
        // và bản ghi sẽ tự động bị ẩn đi khỏi các câu lệnh SELECT.
        if (!reviewRepository.existsById(reviewId)) {
            throw new ResourceNotFoundException("Review not found with id: " + reviewId);
        }
        reviewRepository.deleteById(reviewId);
    }

    private PerformanceReviewResponse toResponse(PerformanceReview review) {
        PerformanceReviewResponse response = new PerformanceReviewResponse();
        BeanUtils.copyProperties(review, response);
        return response;
    }
}
