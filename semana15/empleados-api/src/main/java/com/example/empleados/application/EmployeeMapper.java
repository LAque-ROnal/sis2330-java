package com.example.empleados.application;

import com.example.empleados.domain.model.Employee;
import com.example.empleados.domain.model.Salary;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMapper {

    public Employee toDomain(Long id, EmployeeRequest r) {
        return new Employee(id, r.getNombre(), r.getEmail(),
                new Salary(r.getSalario()), r.getDepartamento());
    }

    public EmployeeResponse toResponse(Employee e) {
        return new EmployeeResponse(e.getId(), e.getNombre(), e.getEmail(),
                e.getSalary().getAmount(), e.getDepartamento());
    }
}