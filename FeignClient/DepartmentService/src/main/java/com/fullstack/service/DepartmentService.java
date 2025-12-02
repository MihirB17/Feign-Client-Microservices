package com.fullstack.service;

import com.fullstack.entity.Department;
import com.fullstack.repository.DepartmentRespository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DepartmentService implements IDepartmentService{

    private final DepartmentRespository departmentRespository;

    @Override
    public Department save(Department department) {
        return departmentRespository.save(department);
    }

    @Override
    public Optional<Department> findById(long deptId) {
        return departmentRespository.findById(deptId);
    }
}
