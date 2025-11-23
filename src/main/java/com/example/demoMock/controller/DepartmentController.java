package com.example.demoMock.controller;

import com.example.demoMock.exception.EmployeeNotFoundException;
import com.example.demoMock.model.Employee;
import com.example.demoMock.service.DepartmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/department")
public class DepartmentController {
    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @GetMapping("/{departmentId}/salary/sum")
    public Double getEmployeeWithSumSalaryInDepartment(@PathVariable Integer departmentId) {
        if (departmentId == null || departmentId < 1) {
            throw new EmployeeNotFoundException("Ошибка: некорректный ID отдела");
        }
        return departmentService.getEmployeeWithSumSalaryInDepartment(departmentId);
    }

    @GetMapping("/{departmentId}/salary/max")
    public Employee getEmployeeWithMaxSalary(@PathVariable Integer departmentId) {
        if (departmentId == null || departmentId < 1) {
            throw new EmployeeNotFoundException("Ошибка: некорректный ID отдела");
        }
        return departmentService.findEmployeeWithMaxSalary(departmentId);
    }

    @GetMapping("/{departmentId}/salary/min")
    public Employee getEmployeeWithMinSalary(@PathVariable Integer departmentId) {
        if (departmentId == null || departmentId < 1) {
            throw new EmployeeNotFoundException("Ошибка: некорректный ID отдела");
        }
        return departmentService.findEmployeeWithMinSalary(departmentId);
    }

    @GetMapping("/{departmentId}/employees")
    public List<Employee> getAllEmployeesInDepartment(@PathVariable Integer departmentId) {
        if (departmentId == null || departmentId < 1) {
            throw new EmployeeNotFoundException("Ошибка: некорректный ID отдела");
        }
        return departmentService.getAllEmployeesInDepartment(departmentId);
    }

    @GetMapping("/allByDepartment")
    public Map<Integer, List<Employee>> getAllEmployeesByDepartment() {
        return departmentService.getAllEmployeesByDepartment();
    }
}
