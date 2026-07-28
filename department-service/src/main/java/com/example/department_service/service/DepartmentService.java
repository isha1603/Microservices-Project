package com.example.department_service.service;

import com.example.department_service.entity.Department;
import com.example.department_service.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

@Service
public class DepartmentService {

    private final DepartmentRepository repository;

    public DepartmentService(DepartmentRepository repository) {
        this.repository = repository;
    }

    public Department saveDepartment(Department department) {
        return repository.save(department);
    }
    public Department getDepartmentById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Department not found"));
    }
}