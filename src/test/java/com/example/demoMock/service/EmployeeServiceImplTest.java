package com.example.demoMock.service;

import static org.junit.jupiter.api.Assertions.*;

import com.example.demoMock.exception.*;
import com.example.demoMock.model.Employee;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

class EmployeeServiceImplTest {

    private EmployeeService employeeService;

    @BeforeEach
    void setUp() {
        employeeService = new EmployeeServiceImpl();
    }

    @Test
    void shouldAddEmployee() {
        Employee employee = employeeService.addEmployee("Иван", "Иванов", 1, 50000);
        assertEquals("Иван", employee.getFirstName());
        assertEquals("Иванов", employee.getLastName());
        assertEquals(1, employee.getDepartment());
        assertEquals(50000, employee.getSalary());
    }

    @Test
    void shouldThrowEmployeeStorageIsFullExceptionWhenAddingBeyondLimit() {
        // Заполняем до лимита (10 сотрудников)
        for (int i = 0; i < 10; i++) {
            employeeService.addEmployee("Имя" + i, "Фамилия" + i, 1, 50000);
        }
        // Пытаемся добавить 11‑го
        assertThrows(EmployeeStorageIsFullException.class, () ->
                employeeService.addEmployee("Лишний", "Сотрудник", 1, 50000)
        );
    }

    @Test
    void shouldThrowEmployeeAlreadyAddedExceptionWhenAddingDuplicate() {
        employeeService.addEmployee("Иван", "Иванов", 1, 50000);
        assertThrows(EmployeeAlreadyAddedException.class, () ->
                employeeService.addEmployee("Иван", "Иванов", 1, 50000)
        );
    }

    @Test
    void shouldRemoveEmployee() {
        employeeService.addEmployee("Иван", "Иванов", 1, 50000);
        Employee removed = employeeService.removeEmployee("Иван", "Иванов", 1, 50000);
        assertEquals("Иван", removed.getFirstName());
        assertEquals("Иванов", removed.getLastName());
    }

    @Test
    void shouldThrowEmployeeNotFoundExceptionWhenRemovingNonExistent() {
        assertThrows(EmployeeNotFoundException.class, () ->
                employeeService.removeEmployee("Не", "Существует", 999, 99999)
        );
    }

    @Test
    void shouldFindEmployee() {
        employeeService.addEmployee("Иван", "Иванов", 1, 50000);
        Employee found = employeeService.findEmployee("Иван", "Иванов", 1, 50000);
        assertEquals("Иван", found.getFirstName());
    }

    @Test
    void shouldThrowEmployeeNotFoundExceptionWhenFindingNonExistent() {
        assertThrows(EmployeeNotFoundException.class, () ->
                employeeService.findEmployee("Не", "Существует", 999, 99999)
        );
    }

    @Test
    void shouldGetAllEmployees() {
        employeeService.addEmployee("Иван", "Иванов", 1, 50000);
        employeeService.addEmployee("Пётр", "Петров", 2, 60000);
        List<Employee> all = employeeService.getAllEmployees();
        assertEquals(2, all.size());
        assertTrue(all.contains(new Employee("Иван", "Иванов", 1, 50000)));
        assertTrue(all.contains(new Employee("Пётр", "Петров", 2, 60000)));
    }

    @Test
    void shouldReturnMaxEmployeesLimit() {
        assertEquals(10, employeeService.getMaxEmployees());
    }
}