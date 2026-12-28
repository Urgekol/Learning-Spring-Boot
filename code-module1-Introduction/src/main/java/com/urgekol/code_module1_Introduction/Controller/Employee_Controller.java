package com.urgekol.code_module1_Introduction.Controller;

import com.urgekol.code_module1_Introduction.DTO.EmployeeDTO;
import com.urgekol.code_module1_Introduction.Entities.Employee_Entity;
import com.urgekol.code_module1_Introduction.Services.Employee_Service;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<?> getEmployeeById(@PathVariable Integer employeeId)
    {
        EmployeeDTO employee = employee_service.getEmployeeById(employeeId);

        if (employee == null)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                                    .body("Employee Not Found");
        }

        return ResponseEntity.ok(employee);
    }

    // GET /employees
    @GetMapping
    public List<Employee_Entity> getEmployees()
    {
        return employee_service.getEmployees();

        /*
            SELECT *
            FROM employees;
        */
    }

    // POST /employees
    @PostMapping
    public EmployeeDTO createEmployee(@Valid
                                      @RequestBody EmployeeDTO inputEmployee)
    {
        return employee_service.createEmployee(inputEmployee);
    }

    // PUT /employees/{employeeId}
    @PutMapping("/{employeeId}")
    public EmployeeDTO updateEmployeeId(@PathVariable Integer employeeId, @RequestBody EmployeeDTO employeeDTO)
    {
        return employee_service.updateEmployeeId(
                employeeId,
                employeeDTO
        );
    }

    // PATCH /employees/{employeeId}
    @PatchMapping("/{employeeId}")
    public ResponseEntity<?> patchEmployee(@PathVariable Integer employeeId,
                                           @RequestBody EmployeeDTO employeeDTO)
    {
        EmployeeDTO employee = employee_service.patchEmployee(employeeId, employeeDTO);

        return ResponseEntity.ok(employee);
    }

    @DeleteMapping("/{employeeId}")
    public ResponseEntity<String> deleteEmployeeId(@PathVariable Integer employeeId)
    {
        boolean exists = employee_service.deleteEmployee(employeeId);

        if (!exists)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                                    .body("Employee Not Found");
        }

        return ResponseEntity.ok("Employee Deleted Successfully");
    }
}