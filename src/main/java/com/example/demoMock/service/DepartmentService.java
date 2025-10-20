package com.example.demoMock.service;

import com.example.demoMock.model.Employee;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public interface DepartmentService {
    public Employee findEmployeeWithMaxSalary(int departmentId);

    public Employee findEmployeeWithMinSalary(int departmentId);

    public List<Employee> getAllEmployeesInDepartment(int departmentId);

    public Map<Integer, List<Employee>> getAllEmployeesByDepartment();
}
