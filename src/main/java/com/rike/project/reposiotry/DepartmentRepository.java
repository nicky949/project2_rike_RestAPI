package com.rike.project.reposiotry;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rike.project.entity.Department;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Integer> {
    
}
