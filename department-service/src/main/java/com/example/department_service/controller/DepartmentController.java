package com.example.department_service.controller;

import com.example.department_service.service.DepartmentService;
import org.springframework.web.bind.annotation.*;
import com.example.department_service.entity.Department;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    private final DepartmentService service;

    public DepartmentController(DepartmentService service) {
        this.service = service;
    }
    @PostMapping
    public Department createDepartment(@RequestBody Department department) {
        return service.saveDepartment(department);
    }
    @GetMapping("/{id}")
    public Department getDepartment(@PathVariable Long id) {
        return service.getDepartmentById(id);
    }
}