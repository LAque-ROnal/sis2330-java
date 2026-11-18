package com.example.empleados.domain.repository;

import com.example.empleados.domain.model.Employee;
import java.util.List;
import java.util.Optional;

public interface EmployeeRepository {
    Optional<Employee> findById(Long id);
    List<Employee> findAll();
    Employee save(Employee employee);
    void deleteById(Long id);
    boolean existsById(Long id);
}