package com.example.empleados.application;

import com.example.empleados.domain.model.Employee;
import com.example.empleados.domain.model.Salary;
import com.example.empleados.domain.repository.EmployeeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.math.BigDecimal;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository repository;

    private EmployeeService service;

    @BeforeEach
    void setUp() {
        service = new EmployeeService(repository, new EmployeeMapper());
    }

    @Test
    void createGuardaYDevuelveConId() {
        EmployeeRequest req = new EmployeeRequest();
        req.setNombre("Ana");
        req.setEmail("ana@mail.com");
        req.setSalario(new BigDecimal("5000"));
        req.setDepartamento("TI");
        when(repository.save(any(Employee.class))).thenAnswer(inv -> {
            Employee e = inv.getArgument(0);
            return new Employee(1L, e.getNombre(), e.getEmail(), e.getSalary(), e.getDepartamento());
        });

        EmployeeResponse res = service.create(req);

        assertEquals(1L, res.getId());
        assertEquals("Ana", res.getNombre());
    }

    @Test
    void findByIdDevuelveEmpleado() {
        Employee e = new Employee(1L, "Ana", "ana@mail.com", new Salary(new BigDecimal("5000")), "TI");
        when(repository.findById(1L)).thenReturn(Optional.of(e));

        assertEquals("Ana", service.findById(1L).getNombre());
    }

    @Test
    void findByIdLanzaSiNoExiste() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(EmployeeNotFoundException.class, () -> service.findById(99L));
    }

    @Test
    void deleteLanzaSiNoExiste() {
        when(repository.existsById(99L)).thenReturn(false);

        assertThrows(EmployeeNotFoundException.class, () -> service.delete(99L));
        verify(repository, never()).deleteById(any());
    }
}