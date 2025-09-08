package com.sidv.ems2.dto.request.employee;

import com.sidv.ems2.entity.enums.EmployeeStatus;
import com.sidv.ems2.entity.enums.PositionLevel;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateEmployeeRequest {
    @NotBlank(message = "Full name must not be blank")
    @Size(min = 3, max = 150)
    private String fullName;

    @NotBlank(message = "Job title must not be blank")
    private String jobTitle;

    @NotBlank(message = "Email must not be blank")
    @Email(message = "Email should be valid")
    private String email;

    @NotNull(message = "Status must not be null")
    private EmployeeStatus status;

    @NotNull(message = "Position level must not be null")
    private PositionLevel positionLevel;
}
