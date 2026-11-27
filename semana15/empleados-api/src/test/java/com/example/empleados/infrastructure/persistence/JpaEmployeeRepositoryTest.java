package com.example.empleados.infrastructure.persistence;

import com.example.empleados.domain.model.Employee;
import com.example.empleados.domain.model.Salary;
import com.example.empleados.domain.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class JpaEmployeeRepositoryTest {

    @Autowired
    private EmployeeRepository repository;

    private Employee nuevo() {
        return new Employee(null, "Luis", "luis@mail.com", new Salary(new BigDecimal("3000")), "Ventas");
    }

    @Test
    void guardaYBuscaPorId() {
        Employee guardado = repository.save(nuevo());

        assertNotNull(guardado.getId());
        assertEquals("Luis", repository.findById(guardado.getId()).orElseThrow().getNombre());
    }

    @Test
    void existsByIdFunciona() {
        Employee guardado = repository.save(nuevo());

        assertTrue(repository.existsById(guardado.getId()));
        assertFalse(repository.existsById(9999L));
    }

    @Test
    void deleteByIdElimina() {
        Employee guardado = repository.save(nuevo());

        repository.deleteById(guardado.getId());

        assertTrue(repository.findById(guardado.getId()).isEmpty());
    }
}