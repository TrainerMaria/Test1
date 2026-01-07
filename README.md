# Spring Boot Testing Demo (JUnit + Mockito + Spring Boot)

This mini project is designed for **training/demo** to cover:

- Testing types: Unit / Integration (plus short notes on Contract & E2E in class)
- JUnit 5 basics
- Mockito basics
- `@Mock`, `@InjectMocks`
- `@WebMvcTest` + `@MockBean` (Spring context slice test)
- `@SpringBootTest` (integration test / context loads)

## Prerequisites
- Java 21
- Maven 3.9+

## Run the app
```bash
mvn spring-boot:run
```

Open:
- `GET http://localhost:8080/employees/1/annual`  -> returns annual salary

## Run tests
```bash
mvn test
```

## Test classes included
- `EmployeeServiceUnitTest` (Pure unit test, no Spring context)
- `EmployeeControllerWebMvcTest` (Web slice test with `@WebMvcTest` + `@MockBean`)
- `ContextLoadsIntegrationTest` (`@SpringBootTest` integration test)
