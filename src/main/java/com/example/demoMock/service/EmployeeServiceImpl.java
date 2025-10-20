package com.example.demoMock.service;

import com.example.demoMock.exception.EmployeeAlreadyAddedException;
import com.example.demoMock.exception.EmployeeNotFoundException;
import com.example.demoMock.exception.EmployeeStorageIsFullException;
import com.example.demoMock.model.Employee;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class EmployeeServiceImpl implements EmployeeService {

    private static final int maxEmployees = 10; // Константа с максимальным количеством сотрудников
    private final List<Employee> employees = new ArrayList<>();  // Коллекция для хранения сотрудников

@Override
    public Employee addEmployee(String firstName, String lastName, int department, double salary) {
        if (employees.size() >= maxEmployees) {
            throw new EmployeeStorageIsFullException("Превышено максимальное количество сотрудников.");
        }

        Employee employee = new Employee(firstName, lastName, department, salary);
        if (employees.contains(employee)) {
            throw new EmployeeAlreadyAddedException("Сотрудник " + firstName + " " + lastName + " уже добавлен.");
        }

        employees.add(employee);
        return employee;
    }
    @Override
    public Employee removeEmployee(String firstName, String lastName, int department, double salary) {
        Employee employeeToRemove = new Employee(firstName, lastName, department, salary);
        if (!employees.contains(employeeToRemove)) {
            throw new EmployeeNotFoundException("Сотрудник " + firstName + " " + lastName + " не найден.");
        }

        employees.remove(employeeToRemove);
        return employeeToRemove;
    }
    @Override
    public Employee findEmployee(String firstName, String lastName, int department, double salary) {
        Employee employeeToFind = new Employee(firstName, lastName, department, salary);
        for (Employee employee : employees) {
            if (employee.equals(employeeToFind)) {
                return employee;
            }
        }

        throw new EmployeeNotFoundException("Сотрудник " + firstName + " " + lastName + " не найден.");
    }
    @Override
    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employees);
    }
    @Override
    public int getMaxEmployees() {
        return maxEmployees;
    }
}
