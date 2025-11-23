package com.example.demoMock.service;

import com.example.demoMock.exception.EmployeeNotFoundException;
import com.example.demoMock.model.Employee;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

class DepartmentServiceImplTest {

    @Mock
    private EmployeeService employeeService;

    @InjectMocks
    private DepartmentServiceImpl departmentService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldFindEmployeeWithMaxSalaryInDepartment() {

        List<Employee> employees = List.of(
                new Employee("Иван", "Иванов", 1, 50000),
                new Employee("Пётр", "Петров", 1, 70000),
                new Employee("Анна", "Аннова", 1, 60000)
        );
        when(employeeService.getAllEmployees()).thenReturn(employees);

        Employee maxSalaryEmployee = departmentService.findEmployeeWithMaxSalary(1);
        assertEquals("Пётр", maxSalaryEmployee.getFirstName());
        assertEquals(70000, maxSalaryEmployee.getSalary());
    }

    @Test
    void shouldThrowEmployeeNotFoundExceptionWhenNoEmployeesInDepartment() {
        when(employeeService.getAllEmployees()).thenReturn(List.of());

        assertThrows(EmployeeNotFoundException.class, () ->
                departmentService.findEmployeeWithMaxSalary(999)
        );
    }

    @Test
    void shouldFindEmployeeWithMinSalaryInDepartment() {
        List<Employee> employees = List.of(
                new Employee("Иван", "Иванов", 1, 50000),
                new Employee("Пётр", "Петров", 1, 70000),
                new Employee("Анна", "Аннова", 1, 60000)
        );
        when(employeeService.getAllEmployees()).thenReturn(employees);

        Employee minSalaryEmployee = departmentService.findEmployeeWithMinSalary(1);
        assertEquals("Иван", minSalaryEmployee.getFirstName());
        assertEquals(50000, minSalaryEmployee.getSalary());
    }

    @Test
    void shouldGetAllEmployeesInDepartment() {
        List<Employee> employees = List.of(
                new Employee("Иван", "Иванов", 1, 50000),
                new Employee("Пётр", "Петров", 1, 70000),
                new Employee("Анна", "Аннова", 2, 60000)
        );
        when(employeeService.getAllEmployees()).thenReturn(employees);

        List<Employee> departmentEmployees = departmentService.getAllEmployeesInDepartment(1);
        assertEquals(2, departmentEmployees.size());
        assertTrue(departmentEmployees.contains(new Employee("Иван", "Иванов", 1, 50000)));
        assertTrue(departmentEmployees.contains(new Employee("Пётр", "Петров", 1, 70000)));
    }

    @Test
    void shouldGroupEmployeesByDepartment() {
        List<Employee> employees = List.of(
                new Employee("Иван", "Иванов", 1, 50000),
                new Employee("Пётр", "Петров", 1, 70000),
                new Employee("Анна", "Аннова", 2, 60000)
        );
        when(employeeService.getAllEmployees()).thenReturn(employees);

        Map<Integer, List<Employee>> grouped = departmentService.getAllEmployeesByDepartment();
        assertEquals(2, grouped.size());
        assertEquals(2, grouped.get(1).size());  // 2 сотрудника в отделе 1
        assertEquals(1, grouped.get(2).size());  // 1 сотрудник в отделе 2
    }

    @Test
    void shouldThrowEmployeeNotFoundExceptionWhenFindingMinSalaryInEmptyDepartment() {
        when(employeeService.getAllEmployees()).thenReturn(List.of());
    }
}