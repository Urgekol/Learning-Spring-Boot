package com.urgekol.code_module1_Introduction.Controller;

import com.urgekol.code_module1_Introduction.DTO.EmployeeDTO;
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
    public EmployeeDTO getEmployeeById(@PathVariable Integer employeeId)
    {
        return employee_service.getEmployeeById(employeeId);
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
    public ResponseEntity<EmployeeDTO> createEmployee(@Valid
                                                      @RequestBody EmployeeDTO inputEmployee)
    {
        EmployeeDTO employee = employee_service.createEmployee(inputEmployee);

        return ResponseEntity.status(HttpStatus.CREATED).body(employee);    // 201
    }

    // PUT /employees/{employeeId}
    @PutMapping("/{employeeId}")
    public EmployeeDTO updateEmployeeId(@PathVariable Integer employeeId,
                                        @Valid @RequestBody EmployeeDTO employeeDTO)
    {
        return employee_service.updateEmployeeId(employeeId, employeeDTO);
    }

    // PATCH /employees/{employeeId}
    @PatchMapping("/{employeeId}")
    public EmployeeDTO patchEmployee(@PathVariable Integer employeeId,
                                     @RequestBody EmployeeDTO employeeDTO)   // No @Valid: only some fields are sent
    {
        return employee_service.patchEmployee(employeeId, employeeDTO);
    }

    // DELETE /employees/{employeeId}
    @DeleteMapping("/{employeeId}")
    public ResponseEntity<String> deleteEmployeeId(@PathVariable Integer employeeId)
    {
        employee_service.deleteEmployee(employeeId);

        return ResponseEntity.ok("Employee Deleted Successfully");
    }
}