package com.nilesh.secureemployee.service;

import com.nilesh.secureemployee.entity.Employee;

import java.util.List;

public interface EmployeeService {

    List<Employee> getAllEmployees();

    Employee getEmployeeById(Long id);

    Employee saveEmployee(Employee employee);

    Employee updateEmployee(Long id, Employee employee);

    void deleteEmployee(Long id);

    long getEmployeeCount();

    long getDepartmentCount();

}