package com.example.demoMock.controller;

import com.example.demoMock.model.Employee;
import com.example.demoMock.service.EmployeeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping(path = "/add")
    public Employee addEmployee(@RequestParam(required = true) String firstName,
                                @RequestParam(required = true) String lastName,
                                @RequestParam(required = true) int department,
                                @RequestParam(required = true) double salary) {



        return employeeService.addEmployee(firstName, lastName, department, salary);
    }

    @GetMapping(path = "/remove")
    public Employee removeEmployee(@RequestParam(required = true) String firstName,
                                   @RequestParam(required = true) String lastName,
                                   @RequestParam(required = true) int department,
                                   @RequestParam(required = true) double salary) {
        return employeeService.removeEmployee(firstName, lastName, department, salary);
    }

    @GetMapping(path = "/find")
    public Employee findEmployee(@RequestParam(required = true) String firstName,
                                 @RequestParam(required = true) String lastName,
                                 @RequestParam(required = true) int department,
                                 @RequestParam(required = true) double salary) {
        return employeeService.findEmployee(firstName, lastName, department, salary) ;
    }

    @GetMapping(path = "/all")
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }
}
