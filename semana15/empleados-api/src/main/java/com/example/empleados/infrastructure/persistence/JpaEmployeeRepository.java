package com.example.empleados.infrastructure.persistence;

import com.example.empleados.domain.model.Employee;
import com.example.empleados.domain.model.Salary;
import com.example.empleados.domain.repository.EmployeeRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public class JpaEmployeeRepository implements EmployeeRepository {

    private final SpringDataEmployeeRepo repo;

    public JpaEmployeeRepository(SpringDataEmployeeRepo repo) {
        this.repo = repo;
    }

    @Override
    public Optional<Employee> findById(Long id) {
        return repo.findById(id).map(this::toDomain);
    }

    @Override
    public List<Employee> findAll() {
        return repo.findAll().stream().map(this::toDomain).toList();
    }

    @Override
    public Employee save(Employee employee) {
        return toDomain(repo.save(toJpa(employee)));
    }

    @Override
    public void deleteById(Long id) {
        repo.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return repo.existsById(id);
    }

    private Employee toDomain(EmployeeJpaEntity e) {
        return new Employee(e.getId(), e.getNombre(), e.getEmail(),
                new Salary(e.getSalario()), e.getDepartamento());
    }

    private EmployeeJpaEntity toJpa(Employee e) {
        EmployeeJpaEntity j = new EmployeeJpaEntity();
        j.setId(e.getId());
        j.setNombre(e.getNombre());
        j.setEmail(e.getEmail());
        j.setSalario(e.getSalary().getAmount());
        j.setDepartamento(e.getDepartamento());
        return j;
    }
}