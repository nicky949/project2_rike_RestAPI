package com.rike.project.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import com.rike.project.entity.Employee;
import com.rike.project.service.EmployeeService;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("")
    public List<Employee> getAllList() {
        List<Employee> list = employeeService.getAllEmployee();
        return list;
    }

    @PostMapping("/create")
    public Employee getMethodName(@RequestBody Employee employee) {

        return employeeService.createEmployee(employee);
    }

    @PutMapping("edit/{id}")
    public Employee putMethodName(@PathVariable Integer id, @RequestBody Employee employee) {

        return employeeService.editEmployee(employee, id);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEmployee(@PathVariable Integer id) {
        employeeService.deteleEmployee(id);
    }

}
