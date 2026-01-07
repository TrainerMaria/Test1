package com.maria.testing.web;

import com.maria.testing.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @GetMapping("/{id}/annual")
    public double annual(@PathVariable Long id) {
        return service.getAnnualSalary(id);
    }
}
