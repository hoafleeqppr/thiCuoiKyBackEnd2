package com.example.baiktra.repository;

import com.example.baiktra.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
    @Query("SELECT s FROM Employee s ORDER BY s.employee_id DESC")
    List<Employee> findLatestEmployees();

    List<Employee> findByNameContainingIgnoreCase(String keyword);
}
