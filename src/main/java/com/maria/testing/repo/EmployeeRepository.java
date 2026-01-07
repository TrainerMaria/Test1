package com.maria.testing.repo;

import com.maria.testing.domain.Employee;

/**
 * Repository abstraction to demonstrate mocking.
 * (In real projects, this could be a Spring Data JPA repository.)
 */
public interface EmployeeRepository {
    Employee findById(Long id);
}
