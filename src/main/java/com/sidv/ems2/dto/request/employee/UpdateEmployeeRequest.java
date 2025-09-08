package com.sidv.ems2.dto.request.employee;

import com.sidv.ems2.entity.enums.EmployeeStatus;
import com.sidv.ems2.entity.enums.PositionLevel;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.UUID;

@Data
public class UpdateEmployeeRequest {
    @Size(min = 3, max = 150)
    private String fullName;

    private String jobTitle;

    @Email(message = "Email should be valid")
    private String email;

    private EmployeeStatus status;

    private PositionLevel positionLevel;

    private UUID departmentId;

    @NotNull(message = "Version must be provided for update")
    private Long version;
}
