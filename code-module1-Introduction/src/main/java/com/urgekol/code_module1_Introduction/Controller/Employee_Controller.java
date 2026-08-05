package com.urgekol.code_module1_Introduction.Controller;

import com.urgekol.code_module1_Introduction.DTO.EmployeeDTO;
import com.urgekol.code_module1_Introduction.Services.Employee_Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class Employee_Controller
{
    private final Employee_Service employee_service;

    // Constructor Injection
    public Employee_Controller(Employee_Service employee_service)
    {
        this.employee_service = employee_service;
    }

    // GET /employees/{employeeId}
    @GetMapping("/{employeeId}")
    public EmployeeDTO getEmployeeById(@PathVariable(name = "employeeId") Integer id)
    {
        return employee_service.getEmployeeById(id);

        /*
            SELECT *
            FROM employees
            WHERE id = ?;
        */
    }

    // GET /employees
    @GetMapping
    public List<EmployeeDTO> getEmployees()
    {
        return employee_service.getEmployees();

        /*
            SELECT *
            FROM employees;
        */
    }

    // POST /employees
    @PostMapping
    public EmployeeDTO createEmployee(@RequestBody EmployeeDTO inputEmployee)
    {
        return employee_service.createEmployee(inputEmployee);
    }
}