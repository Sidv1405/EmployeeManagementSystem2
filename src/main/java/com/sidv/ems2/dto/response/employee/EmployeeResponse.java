package com.sidv.ems2.dto.response.employee;

import com.sidv.ems2.entity.enums.EmployeeStatus;
import com.sidv.ems2.entity.enums.PositionLevel;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class EmployeeResponse {
    private UUID id;
    private String fullName;
    private String jobTitle;
    private String email;
    private EmployeeStatus status;
    private PositionLevel positionLevel;
    private UUID departmentId;
    private String departmentName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Long version;
}