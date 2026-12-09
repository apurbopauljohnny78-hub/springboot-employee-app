
package com.example.employee.service;

import com.example.employee.model.Employee;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Comparator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class EmployeeService {

    private final Map<Long, Employee> employees =
            new ConcurrentHashMap<>();

    private final AtomicLong counter = new AtomicLong(3);

    // Initialize sample employee records
    public EmployeeService() {

        employees.put(1L, new Employee(
                1L, "John Smith",
                "Engineering", "DevOps Engineer"));

        employees.put(2L, new Employee(
                2L, "Sarah Wilson",
                "Cyber Security", "Security Engineer"));

        employees.put(3L, new Employee(
                3L, "David Brown",
                "Technical Support", "Support Manager"));
    }

    // Retrieve all employees
    public List<Employee> getAllEmployees() {

        return employees.values()
                .stream()
                .sorted(Comparator.comparing(Employee::getId))
                .toList();
    }

    // Retrieve employee by ID
    public Optional<Employee> getEmployeeById(Long id) {

        return Optional.ofNullable(employees.get(id));
    }

    // Add a new employee
    public Employee addEmployee(Employee employee) {

        Long id = counter.incrementAndGet();

        employee.setId(id);
        employees.put(id, employee);

        return employee;
    }

    // Update an existing employee
    public Optional<Employee> updateEmployee(
            Long id, Employee employee) {

        Employee updated = employees.computeIfPresent(
                id, (key, existing) -> new Employee(
                        key,
                        employee.getName(),
                        employee.getDepartment(),
                        employee.getDesignation()));

        return Optional.ofNullable(updated);
    }

    // Delete an employee
    public boolean deleteEmployee(Long id) {

        return employees.remove(id) != null;
    }
}
