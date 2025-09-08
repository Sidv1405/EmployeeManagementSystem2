package com.sidv.ems2.controller;

import com.sidv.ems2.dto.request.employee.CreateEmployeeRequest;
import com.sidv.ems2.dto.request.employee.UpdateEmployeeRequest;
import com.sidv.ems2.dto.response.employee.EmployeeResponse;
import com.sidv.ems2.entity.enums.EmployeeStatus;
import com.sidv.ems2.entity.enums.PositionLevel;
import com.sidv.ems2.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @PostMapping("/departments/{departmentId}/employees")
    public ResponseEntity<EmployeeResponse> addEmployeeToDepartment(@PathVariable UUID departmentId, @Valid @RequestBody CreateEmployeeRequest request) {
        EmployeeResponse response = employeeService.addEmployeeToDepartment(departmentId, request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/departments/{departmentId}/employees")
    public ResponseEntity<Page<EmployeeResponse>> getEmployeesByDepartment(
            @PathVariable UUID departmentId,
            @RequestParam(required = false) EmployeeStatus status,
            @RequestParam(required = false) PositionLevel level,
            Pageable pageable) {
        Page<EmployeeResponse> employees = employeeService.findAllEmployees(departmentId, status, level, pageable);
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/employees/{id}")
    public ResponseEntity<EmployeeResponse> getEmployeeById(@PathVariable UUID id) {
        EmployeeResponse employee = employeeService.findEmployeeById(id);
        return ResponseEntity.ok(employee);
    }

    @PutMapping("/employees/{id}")
    public ResponseEntity<EmployeeResponse> updateEmployee(@PathVariable UUID id, @Valid @RequestBody UpdateEmployeeRequest request) {
        EmployeeResponse updatedEmployee = employeeService.updateEmployee(id, request);
        return ResponseEntity.ok(updatedEmployee);
    }

    @DeleteMapping("/employees/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable UUID id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }
}
