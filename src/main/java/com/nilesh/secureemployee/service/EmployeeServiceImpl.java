package com.nilesh.secureemployee.service;

import com.nilesh.secureemployee.entity.Employee;
import com.nilesh.secureemployee.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee getEmployeeById(Long id) {

        return employeeRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found"));
    }

    @Override
    public Employee saveEmployee(Employee employee) {

        if(employeeRepository.existsByEmail(employee.getEmail())){
            throw new RuntimeException("Email already exists");
        }

        return employeeRepository.save(employee);
    }

    @Override
    public Employee updateEmployee(Long id, Employee employee) {

        Employee existing = getEmployeeById(id);

        existing.setFirstName(employee.getFirstName());
        existing.setLastName(employee.getLastName());
        existing.setEmail(employee.getEmail());
        existing.setDepartment(employee.getDepartment());

        return employeeRepository.save(existing);
    }

    @Override
    public void deleteEmployee(Long id) {

        employeeRepository.deleteById(id);

    }
    @Override
    public long getEmployeeCount(){

        return employeeRepository.count();

    }

    @Override
    public long getDepartmentCount() {

        return employeeRepository.countDistinctDepartments();

    }

}