package com.maria.testing.repo;

import com.maria.testing.domain.Employee;
import org.springframework.stereotype.Repository;

import java.util.Map;

/**
 * Simple in-memory repo so the app can run without a database.
 */
@Repository
public class InMemoryEmployeeRepository implements EmployeeRepository {

    private final Map<Long, Employee> store = Map.of(
            1L, new Employee(1L, "Ravi", 50000),
            2L, new Employee(2L, "Anu", 40000)
    );

    @Override
    public Employee findById(Long id) {
        return store.get(id);
    }
}
