package com.rike.project.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.rike.project.entity.Department;
import com.rike.project.reposiotry.DepartmentRepository;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    public List<Department> getAllListDepartment() {
        List<Department> listDepartments = departmentRepository.findAll();
        return listDepartments;
    }

    public Department createDepartment(Department department) {

        return departmentRepository.save(department);
    }

    public Department editDepartment(Integer id, Department department) {

        if (departmentRepository.existsById(id)) {
            Department department1 = new Department();
            department1.setId(id);
            department1.setName(department.getName());
            department1.setStatus(department.isStatus());
            // Nếu entity có field id, có thể đảm bảo đúng id:
            // department.setId(id);
            return departmentRepository.save(department1);
        }
        return null;
    }

    public void deleteDepartment(Integer id) {
        departmentRepository.deleteById(id);
    }
}
