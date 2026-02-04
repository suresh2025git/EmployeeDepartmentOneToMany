package com.example.employeedepartment.controller;

import org.springframework.web.bind.annotation.*;
import com.example.employeedepartment.entity.Department;
import com.example.employeedepartment.service.DepartmentService;

@RestController
@RequestMapping("/department")
public class DepartmentController {
	
	    private final DepartmentService departmentService;

	    public DepartmentController(DepartmentService departmentService) {
	        this.departmentService = departmentService;
	    }

	    @PostMapping
	    public Department save(@RequestBody Department department) {
	        return departmentService.saveDepartment(department);
	    }

	    @GetMapping("/{id}")
	    public Department get(@PathVariable Long id) {
	        return departmentService.getDepartment(id);
	    }
}
