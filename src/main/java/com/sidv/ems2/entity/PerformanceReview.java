package com.sidv.ems2.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;
import java.util.UUID;

@Entity
@Table(name = "performance_review")
@Getter
@Setter
@SQLDelete(sql = "UPDATE performance_review SET deleted = true WHERE id=?")
@SQLRestriction("deleted = false") // <-- Luôn lọc các bản ghi chưa bị xóa
public class PerformanceReview extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @Column(name = "reviewer_email", nullable = false)
    private String reviewerEmail;

    @Column(nullable = false)
    private String feedback;

    @Column(nullable = false)
    private int rating;

    @Column(nullable = false)
    private boolean deleted = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;
}
