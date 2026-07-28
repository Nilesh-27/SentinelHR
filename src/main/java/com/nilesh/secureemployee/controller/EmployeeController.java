package com.nilesh.secureemployee.controller;

import com.nilesh.secureemployee.entity.Employee;
import com.nilesh.secureemployee.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    /**
     * View Employee Dashboard
     * Accessible by ADMIN and EMPLOYEE
     */
    @GetMapping
    public String listEmployees(Model model) {

        model.addAttribute("employees", employeeService.getAllEmployees());

        model.addAttribute("employeeCount",
                employeeService.getEmployeeCount());

        model.addAttribute("departmentCount",
                employeeService.getDepartmentCount());

        // Temporary values (will come from UserService later)
        model.addAttribute("userCount", 2);

        model.addAttribute("securityStatus", "Protected");

        return "employee/employees";
    }

    /**
     * Show Add Employee Form
     * ADMIN only
     */
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/new")
    public String showCreateForm(Model model) {

        model.addAttribute("employee", new Employee());

        return "employee/add-employee";
    }

    /**
     * Save Employee
     * ADMIN only
     */
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public String saveEmployee(
            @Valid @ModelAttribute("employee") Employee employee,
            BindingResult result) {

        if (result.hasErrors()) {
            return "employee/add-employee";
        }

        employeeService.saveEmployee(employee);

        return "redirect:/employees";
    }

    /**
     * Show Edit Employee Form
     * ADMIN only
     */
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id,
                               Model model) {

        model.addAttribute("employee",
                employeeService.getEmployeeById(id));

        return "employee/edit-employee";
    }

    /**
     * Update Employee
     * ADMIN only
     */
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/update/{id}")
    public String updateEmployee(
            @PathVariable Long id,
            @Valid @ModelAttribute("employee") Employee employee,
            BindingResult result) {

        if (result.hasErrors()) {
            return "employee/edit-employee";
        }

        employeeService.updateEmployee(id, employee);

        return "redirect:/employees";
    }

    /**
     * Delete Employee
     * ADMIN only
     */
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable Long id) {

        employeeService.deleteEmployee(id);

        return "redirect:/employees";
    }
}