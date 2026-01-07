package com.maria.testing.web;

import com.maria.testing.service.EmployeeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * WEB LAYER TEST (slice): Loads only MVC components.
 * `@MockBean` replaces Spring bean dependency with Mockito mock in Spring context.
 */
@WebMvcTest(EmployeeController.class)
class EmployeeControllerWebMvcTest {

    @Autowired
    MockMvc mockMvc;

    @MockBean
    EmployeeService service;

    @Test
    void shouldReturnAnnualSalaryFromEndpoint() throws Exception {
        when(service.getAnnualSalary(1L)).thenReturn(600000.0);

        mockMvc.perform(get("/employees/1/annual"))
                .andExpect(status().isOk())
                .andExpect(content().string("600000.0"));

        verify(service).getAnnualSalary(1L);
    }
}
