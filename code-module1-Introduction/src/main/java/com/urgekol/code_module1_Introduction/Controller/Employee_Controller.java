package com.urgekol.code_module1_Introduction.Controller;

import com.urgekol.code_module1_Introduction.Entities.Employee_Entity;
import com.urgekol.code_module1_Introduction.Repository.Employee_Repository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class Employee_Controller
{
    private final Employee_Repository employee_repository;

    public Employee_Controller(Employee_Repository employee_repository)
    {
        this.employee_repository = employee_repository;
    }


    @GetMapping("/{employeeId}")
    public Employee_Entity getEmployeeById(@PathVariable(name="employeeId") Integer id)
    {
        return employee_repository.findById(id).orElse(null);
    }


    @GetMapping
    public List<Employee_Entity> getEmployees(@RequestParam(required=false, name = "inputAge") Integer age,
                                              @RequestParam(required=false) String sortBy)
    {
        return employee_repository.findAll();
    }


    @PostMapping
    public Employee_Entity createEmployee(@RequestBody Employee_Entity inputEmployee)
    {
        return employee_repository.save(inputEmployee);
    }
}