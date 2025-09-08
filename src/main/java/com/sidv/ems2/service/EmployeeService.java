package com.sidv.ems2.service;

import com.sidv.ems2.dto.request.employee.CreateEmployeeRequest;
import com.sidv.ems2.dto.request.employee.UpdateEmployeeRequest;
import com.sidv.ems2.dto.response.employee.EmployeeResponse;
import com.sidv.ems2.entity.enums.EmployeeStatus;
import com.sidv.ems2.entity.enums.PositionLevel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface EmployeeService {
    EmployeeResponse addEmployeeToDepartment(UUID departmentId, CreateEmployeeRequest request);

    Page<EmployeeResponse> findAllEmployees(UUID departmentId, EmployeeStatus status, PositionLevel level, Pageable pageable);

    EmployeeResponse findEmployeeById(UUID id);

    EmployeeResponse updateEmployee(UUID id, UpdateEmployeeRequest request);

    void deleteEmployee(UUID id);
}
