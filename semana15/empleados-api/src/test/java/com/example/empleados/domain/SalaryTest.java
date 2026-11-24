package com.example.empleados.domain;

import com.example.empleados.domain.model.Salary;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class SalaryTest {

    @Test
    void aceptaSalarioPositivo() {
        Salary s = new Salary(new BigDecimal("1500"));
        assertEquals(new BigDecimal("1500"), s.getAmount());
    }

    @Test
    void rechazaSalarioNegativo() {
        assertThrows(IllegalArgumentException.class, () -> new Salary(new BigDecimal("-1")));
    }
}