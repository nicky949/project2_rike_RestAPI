package com.rike.project.controller;

import java.util.List;


import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rike.project.entity.Department;
import com.rike.project.service.DepartmentService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;


@RestController
@RequestMapping("/department")
public class DepartmentController {

    private DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @GetMapping("")
    public List<Department> getAllDepartments() {

        return departmentService.getAllListDepartment();
    }

    @PostMapping("/create")
    public Department creaDepartment(@RequestBody Department department) {

        return departmentService.createDepartment(department);
    }

    @DeleteMapping("/delete/{id}")
    public void deteleDepartment(@PathVariable Integer id){
        departmentService.deleteDepartment(id);
    }

    @PutMapping("edit/{id}")
    public Department editDepartment(@PathVariable Integer id, @RequestBody Department department) {
        return departmentService.editDepartment(id, department);
    }

}
