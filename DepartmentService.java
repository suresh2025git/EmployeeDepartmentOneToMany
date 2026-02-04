package com.example.employeedepartment.service;
import org.springframework.stereotype.Service;
import com.example.employeedepartment.entity.Department;
import com.example.employeedepartment.entity.Employee;
import com.example.employeedepartment.repository.DepartmentRepository;

@Service
public class DepartmentService {

	    private final DepartmentRepository departmentRepository;

	    public DepartmentService(DepartmentRepository departmentRepository) {
	        this.departmentRepository = departmentRepository;
	    }

	    public Department saveDepartment(Department department) {

	        for (Employee e : department.getEmployees()) {
	            e.setDepartment(department);
	        }

	        return departmentRepository.save(department);
	    }

	    public Department getDepartment(Long id) {
	        return departmentRepository.findById(id).orElseThrow();
	    }
}
