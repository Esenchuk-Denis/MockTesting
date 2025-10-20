package com.example.demoMock.service;

import com.example.demoMock.model.Employee;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public interface EmployeeService {

    public Employee addEmployee(String firstName, String lastName, int department, double salary);

    public Employee removeEmployee(String firstName, String lastName, int department, double salary);

    public Employee findEmployee(String firstName, String lastName, int department, double salary);

    public List<Employee> getAllEmployees();

    public int getMaxEmployees();
}


