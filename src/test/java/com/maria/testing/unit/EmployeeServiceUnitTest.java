package com.maria.testing.unit;

import com.maria.testing.domain.Employee;
import com.maria.testing.repo.EmployeeRepository;
import com.maria.testing.service.EmployeeService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * UNIT TEST (fast): No Spring context.
 * Uses Mockito to mock the dependency.
 */
@ExtendWith(MockitoExtension.class)
class EmployeeServiceUnitTest {

    @Mock
    EmployeeRepository repo;

    @InjectMocks
    EmployeeService service;

    @Test
    void shouldReturnAnnualSalary_whenEmployeeExists() {
        when(repo.findById(1L)).thenReturn(new Employee(1L, "Ravi", 50000));

        double annual = service.getAnnualSalary(1L);

        assertEquals(600000.0, annual);
        verify(repo).findById(1L);
    }

    @Test
    void shouldThrow_whenEmployeeMissing() {
        when(repo.findById(99L)).thenReturn(null);

        IllegalArgumentException ex =
                assertThrows(IllegalArgumentException.class, () -> service.getAnnualSalary(99L));

        assertTrue(ex.getMessage().contains("Employee not found"));
        verify(repo).findById(99L);
    }
}
