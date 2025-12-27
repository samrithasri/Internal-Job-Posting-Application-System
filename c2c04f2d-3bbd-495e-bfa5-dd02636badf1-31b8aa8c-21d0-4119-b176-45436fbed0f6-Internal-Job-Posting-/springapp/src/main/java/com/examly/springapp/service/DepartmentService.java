package com.examly.springapp.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.examly.springapp.model.Department;
import java.util.List;

public interface DepartmentService {
    Department addDepartment(Department department);
    Page<Department> getAllDepartments(Pageable pageable);
    List<Department> getAllDepartmentsList();
    Department getDepartmentById(Long id);
    Department updateDepartment(Long id, Department department);
}