package com.sidv.ems2.specification;

import com.sidv.ems2.entity.Employee;
import com.sidv.ems2.entity.enums.EmployeeStatus;
import com.sidv.ems2.entity.enums.PositionLevel;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;
import java.util.UUID;

@Component
public class EmployeeSpecification {

    public Specification<Employee> hasDepartmentId(UUID departmentId) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("department").get("id"), departmentId);
    }

    public Specification<Employee> hasStatus(EmployeeStatus status) {
        return (root, query, criteriaBuilder) ->
                status == null ? criteriaBuilder.conjunction() : criteriaBuilder.equal(root.get("status"), status);
    }

    public Specification<Employee> hasPositionLevel(PositionLevel level) {
        return (root, query, criteriaBuilder) ->
                level == null ? criteriaBuilder.conjunction() : criteriaBuilder.equal(root.get("positionLevel"), level);
    }
}