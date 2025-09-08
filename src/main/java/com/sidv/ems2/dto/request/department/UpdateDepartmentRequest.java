package com.sidv.ems2.dto.request.department;

import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UpdateDepartmentRequest {
    @Size(min = 3, max = 100, message = "Department name must be between 3 and 100 characters")
    private String name;
    private String location;
    private String description;
}
