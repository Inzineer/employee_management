package com.example.employee_management.service;

import com.example.employee_management.model.Employee;
import java.util.List;

public interface EmployeeService {
    Employee createEmployee(Employee employee);
    Employee getEmployeeById(Long id);
    List<Employee> getAllEmployees();
    List<Employee> searchEmployeeByName(String name);
    Employee updateEmployee(Long id,Employee employee);
    void deleteEmployee(Long id);
}
