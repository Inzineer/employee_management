package com.example.employee_management.service;

import com.example.employee_management.model.Department;
import com.example.employee_management.model.Employee;
import com.example.employee_management.repository.DepartmentRepository;
import com.example.employee_management.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @Override
    public Employee createEmployee(Employee employee) {
        Department dept=employee.getDepartment();
        Department existingDept= departmentRepository
                .findByNameIgnoreCase(dept.getName())
                .orElse(dept);
        employee.setDepartment(existingDept);
        return employeeRepository.save(employee);
    }

    @Override
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id).orElseThrow();
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @Override
    public List<Employee> searchEmployeeByName(String name) {
        return employeeRepository.findByNameContainingIgnoreCase(name);
    }

    @Override
    public Employee updateEmployee(Long id, Employee employee) {
        Employee employee1=getEmployeeById(id);
        employee1.setName(employee.getName());
        employee1.setAge(employee.getAge());
        employee1.setEmail(employee.getEmail());

        Department dept=employee.getDepartment();
        Department existingDept=departmentRepository
                .findByNameIgnoreCase(dept.getName())
                .orElse(dept);
        employee1.setDepartment(existingDept);

        return employeeRepository.save(employee1);
    }

    @Override
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }
}
