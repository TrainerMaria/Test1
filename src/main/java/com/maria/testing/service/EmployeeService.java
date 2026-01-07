package com.maria.testing.service;

import com.maria.testing.domain.Employee;
import com.maria.testing.repo.EmployeeRepository;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    private final EmployeeRepository repo;

    public EmployeeService(EmployeeRepository repo) {
        this.repo = repo;
    }

    public double getAnnualSalary(Long id) {
        Employee e = repo.findById(id);
        if (e == null) {
            throw new IllegalArgumentException("Employee not found for id: " + id);
        }
        return e.salary() * 12;
    }
}
