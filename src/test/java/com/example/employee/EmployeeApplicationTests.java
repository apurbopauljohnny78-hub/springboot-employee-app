
package com.example.employee;

import com.example.employee.model.Employee;
import com.example.employee.service.EmployeeService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class EmployeeApplicationTests {

    private EmployeeService employeeService;

    // Initialize fresh employee data before each test
    @BeforeEach
    void setUp() {

        employeeService = new EmployeeService();
    }

    // Test 1: Verify Spring Boot application starts
    @Test
    void contextLoads() {
    }

    // Test 2: Retrieve all employees
    @Test
    void testGetAllEmployees() {

        assertEquals(
                3,
                employeeService.getAllEmployees().size()
        );
    }

    // Test 3: Retrieve employee by ID
    @Test
    void testGetEmployeeById() {

        Employee employee = employeeService
                .getEmployeeById(1L)
                .orElseThrow();

        assertEquals("John Smith", employee.getName());
    }

    // Test 4: Add a new employee
    @Test
    void testAddEmployee() {

        Employee employee = new Employee(
                null,
                "Robert Jones",
                "IT Operations",
                "System Engineer"
        );

        Employee created =
                employeeService.addEmployee(employee);

        assertNotNull(created.getId());

        assertEquals("Robert Jones", created.getName());

        assertEquals(
                4,
                employeeService.getAllEmployees().size()
        );
    }

    // Test 5: Update an existing employee
    @Test
    void testUpdateEmployee() {

        Employee employee = new Employee(
                1L,
                "John Smith",
                "Engineering",
                "Senior DevOps Engineer"
        );

        Employee updated = employeeService
                .updateEmployee(1L, employee)
                .orElseThrow();

        assertEquals(
                "Senior DevOps Engineer",
                updated.getDesignation()
        );
    }

    // Test 6: Delete an employee
    @Test
    void testDeleteEmployee() {

        assertTrue(employeeService.deleteEmployee(1L));

        assertFalse(
                employeeService.getEmployeeById(1L).isPresent()
        );

        assertEquals(
                2,
                employeeService.getAllEmployees().size()
        );
    }

    // Test 7: Retrieve a nonexistent employee
    @Test
    void testEmployeeNotFound() {

        assertTrue(
                employeeService.getEmployeeById(999L).isEmpty()
        );
    }
}
