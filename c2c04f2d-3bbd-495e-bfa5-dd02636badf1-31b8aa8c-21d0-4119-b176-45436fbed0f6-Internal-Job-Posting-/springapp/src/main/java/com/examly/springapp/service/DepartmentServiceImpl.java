package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Department;
import com.examly.springapp.repository.DepartmentRepository;
import java.util.List;

@Service
public class DepartmentServiceImpl implements DepartmentService {
    
    @Autowired
    private DepartmentRepository departmentRepository;
    
    @Override
    public Department addDepartment(Department department) {
        return departmentRepository.save(department);
    }
    
    @Override
    public Page<Department> getAllDepartments(Pageable pageable) {
        return departmentRepository.findAll(pageable);
    }
    
    @Override
    public List<Department> getAllDepartmentsList() {
        return departmentRepository.findAll();
    }
    
    @Override
    public Department getDepartmentById(Long id) {
        return departmentRepository.findById(id).orElse(null);
    }
    
    @Override
    public Department updateDepartment(Long id, Department department) {
        department.setDepartmentId(id);
        return departmentRepository.save(department);
    }
}