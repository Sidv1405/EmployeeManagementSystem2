package com.sidv.ems2.service;

import com.sidv.ems2.dto.request.department.CreateDepartmentRequest;
import com.sidv.ems2.dto.request.department.UpdateDepartmentRequest;
import com.sidv.ems2.dto.response.department.DepartmentResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface DepartmentService {
    DepartmentResponse createDepartment(CreateDepartmentRequest request);

    Page<DepartmentResponse> findAllDepartments(Pageable pageable);

    DepartmentResponse findDepartmentById(UUID id);

    DepartmentResponse findDepartmentByName(String departmentName);

    DepartmentResponse updateDepartment(UUID id, UpdateDepartmentRequest request);

    void deleteDepartment(UUID id);
}
