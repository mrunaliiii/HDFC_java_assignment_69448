package com.example.ems;

import java.util.List;
import java.util.Optional;

public interface EmployeeService {
    Employee saveEmployee(Employee employee);
    List<Employee> getAllEmployees();
    Optional<Employee> getEmployeeById(Long id);
    Employee updateEmployee(Long id, Employee employee);
    void deleteEmployee(Long id);

    List<Employee> getEmployeesByDepartment(String department);
    List<Employee> getEmployeesWithSalaryGreaterThan(Double minSalary);
    List<Employee> searchEmployeesByName(String name);
    List<String> getAllEmployeeEmails();
    Double getAverageSalary();
}

