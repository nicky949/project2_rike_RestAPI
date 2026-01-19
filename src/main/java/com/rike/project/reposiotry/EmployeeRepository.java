package com.rike.project.reposiotry;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rike.project.entity.Employee;

@Repository
public interface EmployeeRepository  extends JpaRepository<Employee,Integer>{
    
}
