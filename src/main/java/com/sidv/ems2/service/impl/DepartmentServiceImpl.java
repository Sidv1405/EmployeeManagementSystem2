package com.sidv.ems2.service.impl;

import com.sidv.ems2.dto.request.department.CreateDepartmentRequest;
import com.sidv.ems2.dto.request.department.UpdateDepartmentRequest;
import com.sidv.ems2.dto.response.department.DepartmentResponse;
import com.sidv.ems2.entity.Department;
import com.sidv.ems2.exception.ResourceNotFoundException;
import com.sidv.ems2.repository.DepartmentRepository;
import com.sidv.ems2.service.DepartmentService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    @Autowired
    public DepartmentServiceImpl(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    @Override
    @Transactional
    public DepartmentResponse createDepartment(CreateDepartmentRequest request) {
        Department department = new Department();
        BeanUtils.copyProperties(request, department);
        Department savedDepartment = departmentRepository.save(department);
        return toResponse(savedDepartment);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<DepartmentResponse> findAllDepartments(Pageable pageable) {
        return departmentRepository.findAll(pageable).map(this::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public DepartmentResponse findDepartmentById(UUID id) {
        Department department = findDepartmentEntityById(id);
        return toResponse(department);
    }

    @Override
    public DepartmentResponse findDepartmentByName(String departmentName) {
        Department department = departmentRepository.findByName(departmentName)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with name: " + departmentName));
        return toResponse(department);
    }

    @Override
    @Transactional
    public DepartmentResponse updateDepartment(UUID id, UpdateDepartmentRequest request) {
        Department existingDepartment = findDepartmentEntityById(id);
        if (request.getName() != null) existingDepartment.setName(request.getName());
        if (request.getLocation() != null) existingDepartment.setLocation(request.getLocation());
        if (request.getDescription() != null) existingDepartment.setDescription(request.getDescription());
        Department updatedDepartment = departmentRepository.save(existingDepartment);
        return toResponse(updatedDepartment);
    }

    @Override
    @Transactional
    public void deleteDepartment(UUID id) {
        if (!departmentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Department not found with id: " + id);
        }
        departmentRepository.deleteById(id);
    }

    private Department findDepartmentEntityById(UUID id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + id));
    }

    private DepartmentResponse toResponse(Department department) {
        DepartmentResponse response = new DepartmentResponse();
        BeanUtils.copyProperties(department, response);
        return response;
    }
}
