package com.maria.testing.integration;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * INTEGRATION TEST: Loads full Spring Boot context.
 * If the application context starts, this test passes.
 */
@SpringBootTest
class ContextLoadsIntegrationTest {

    @Test
    void contextLoads() {
        // intentionally empty
    }
}
