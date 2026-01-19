package com.rike.project.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.rike.project.entity.Employee;
import com.rike.project.reposiotry.DepartmentRepository;
import com.rike.project.reposiotry.EmployeeRepository;

@Service
public class EmployeeService {

  

    private EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository, DepartmentRepository departmentRepository) {
        this.employeeRepository = employeeRepository;
        
    }

    public List<Employee> getAllEmployee() {

        List<Employee> listEmployees = employeeRepository.findAll();
        return listEmployees;
    }

    public Employee createEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    public Employee editEmployee(Employee employee, Integer id) {

        if (employeeRepository.findById(id) != null) {
            Employee employee2 = new Employee();
            employee2.setAddress(employee.getAddress());
            employee2.setPhone(employee.getPhone());
            employee2.setStatus(employee.isStatus());
            employee2.setDepartment(employee.getDepartment());


            return employeeRepository.save(employee2);
        }
        return null;
    }

    public void deteleEmployee(Integer id) {
        employeeRepository.deleteById(id);
     
    }

}
