package com.example.empleados.domain.model;

public class Employee {
    private final Long id;
    private final String nombre;
    private final String email;
    private final Salary salary;
    private final String departamento;

    public Employee(Long id, String nombre, String email, Salary salary, String departamento) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.salary = salary;
        this.departamento = departamento;
    }

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getEmail() { return email; }
    public Salary getSalary() { return salary; }
    public String getDepartamento() { return departamento; }
}