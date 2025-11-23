package com.example.demoMock.service;

import com.example.demoMock.model.Employee;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public interface DepartmentService {
    Employee findEmployeeWithMaxSalary(Integer departmentId);

    Employee findEmployeeWithMinSalary(Integer departmentId);

    List<Employee> getAllEmployeesInDepartment(Integer departmentId);

    Map<Integer, List<Employee>> getAllEmployeesByDepartment();

    Double getEmployeeWithSumSalaryInDepartment(Integer departmentId);
}
