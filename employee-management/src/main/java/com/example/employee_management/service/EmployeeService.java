package com.example.employee_management.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.employee_management.entity.Employee;
import com.example.employee_management.repository.EmployeeRepository;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // Add employee
    public Employee addEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    // get all employee
    public List<Employee> gettAllEmployees() {
        return employeeRepository.findAll();
    }

    // get employee by ID
    public Employee getEmployeeById(Long id) {

    System.out.println("EmployeeService called for ID: " + id);

    return employeeRepository.findById(id)
        .orElseThrow(() -> {
            System.out.println("Employee not found: " + id);

            return new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Employee not found with ID: " + id
            );
        });
    }

    // Update employee
    public Employee updateEmployee(Long id, Employee updatedEmployee) {
        Employee existingEmployee = getEmployeeById(id);

        existingEmployee.setName(updatedEmployee.getName());
        existingEmployee.setDepartment(updatedEmployee.getDepartment());

        return employeeRepository.save(existingEmployee);
    }

    // delete employee
    public void deleteEmployee(Long id) {
        Employee existiEmployee = getEmployeeById(id);
        employeeRepository.delete(existiEmployee);
    }
}
