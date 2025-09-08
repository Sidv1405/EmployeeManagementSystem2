package com.sidv.ems2.service.impl;

import com.sidv.ems2.dto.request.employee.CreateEmployeeRequest;
import com.sidv.ems2.dto.request.employee.UpdateEmployeeRequest;
import com.sidv.ems2.dto.response.employee.EmployeeResponse;
import com.sidv.ems2.entity.Department;
import com.sidv.ems2.entity.Employee;
import com.sidv.ems2.entity.enums.EmployeeStatus;
import com.sidv.ems2.entity.enums.PositionLevel;
import com.sidv.ems2.exception.ConcurrencyException;
import com.sidv.ems2.exception.ResourceNotFoundException;
import com.sidv.ems2.repository.DepartmentRepository;
import com.sidv.ems2.repository.EmployeeRepository;
import com.sidv.ems2.service.EmployeeService;
import com.sidv.ems2.specification.EmployeeSpecification;
import jakarta.persistence.OptimisticLockException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final EmployeeSpecification employeeSpecification;

    @Override
    @Transactional
    public EmployeeResponse addEmployeeToDepartment(UUID departmentId, CreateEmployeeRequest request) {
        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + departmentId));

        Employee employee = new Employee();
        BeanUtils.copyProperties(request, employee);
        employee.setDepartment(department);

        Employee savedEmployee = employeeRepository.save(employee);
        return toResponse(savedEmployee);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<EmployeeResponse> findAllEmployees(
            UUID departmentId,
            EmployeeStatus status,
            PositionLevel level,
            Pageable pageable) {

        Specification<Employee> spec = Specification.allOf(
                employeeSpecification.hasDepartmentId(departmentId),
                employeeSpecification.hasStatus(status),
                employeeSpecification.hasPositionLevel(level)
        );

        return employeeRepository.findAll(spec, pageable).map(this::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public EmployeeResponse findEmployeeById(UUID id) {
        return employeeRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));
    }

    @Override
    @Transactional
    public EmployeeResponse updateEmployee(UUID id, UpdateEmployeeRequest request) {
        try {
            Employee existingEmployee = employeeRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));

            // Optimistic Locking check
            if (!existingEmployee.getVersion().equals(request.getVersion())) {
                throw new ConcurrencyException("The record has been modified by another user. Please refresh and try again.");
            }

            if (request.getFullName() != null) existingEmployee.setFullName(request.getFullName());
            if (request.getJobTitle() != null) existingEmployee.setJobTitle(request.getJobTitle());
            if (request.getEmail() != null) existingEmployee.setEmail(request.getEmail());
            if (request.getStatus() != null) existingEmployee.setStatus(request.getStatus());
            if (request.getPositionLevel() != null) existingEmployee.setPositionLevel(request.getPositionLevel());
            if (request.getDepartmentId() != null) {
                Department newDepartment = departmentRepository.findById(request.getDepartmentId())
                        .orElseThrow(() -> new ResourceNotFoundException("New Department not found with id: " + request.getDepartmentId()));
                existingEmployee.setDepartment(newDepartment);
            }

            Employee updatedEmployee = employeeRepository.save(existingEmployee);
            return toResponse(updatedEmployee);
        } catch (OptimisticLockException ex) {
            throw new ConcurrencyException("The record has been modified by another user. Please refresh and try again.");
        }
    }

    @Override
    @Transactional
    public void deleteEmployee(UUID id) {
        if (!employeeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Employee not found with id: " + id);
        }
        employeeRepository.deleteById(id);
    }

    private EmployeeResponse toResponse(Employee employee) {
        EmployeeResponse response = new EmployeeResponse();
        BeanUtils.copyProperties(employee, response);
        if (employee.getDepartment() != null) {
            response.setDepartmentId(employee.getDepartment().getId());
            response.setDepartmentName(employee.getDepartment().getName());
        }
        return response;
    }
}
