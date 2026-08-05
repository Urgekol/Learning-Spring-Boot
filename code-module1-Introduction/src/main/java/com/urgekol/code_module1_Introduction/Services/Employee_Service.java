package com.urgekol.code_module1_Introduction.Services;

import com.urgekol.code_module1_Introduction.DTO.EmployeeDTO;
import com.urgekol.code_module1_Introduction.Entities.Employee_Entity;
import com.urgekol.code_module1_Introduction.Repository.Employee_Repository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class Employee_Service
{
    private final Employee_Repository employee_repository;

    public Employee_Service(Employee_Repository employee_repository)
    {
        this.employee_repository = employee_repository;
    }

    // GET Employee by ID
    public EmployeeDTO getEmployeeById(Integer id)
    {
        Employee_Entity employee = employee_repository.findById(id).orElse(null);

        if (employee == null)
        {
            return null;
        }

        EmployeeDTO dto = new EmployeeDTO(employee.getName(),
                employee.getEmail(),
                employee.getAge());       // Object return using DTO constructor

        return dto;
    }

    // GET All Employees
    public List<EmployeeDTO> getEmployees()
    {
        List<Employee_Entity> employees = employee_repository.findAll();
        List<EmployeeDTO> employeeDTOList = new ArrayList<>();

        for (Employee_Entity employee : employees)          // The loop will execute once for every Employee_Entity object
        {                                                   // present in the employees list.
            EmployeeDTO dto = new EmployeeDTO(employee.getName(),
                                              employee.getEmail(),
                                              employee.getAge());       // Object return using DTO constructor

            employeeDTOList.add(dto);
        }

        return employeeDTOList;
    }

    // CREATE Employee
    public EmployeeDTO createEmployee(EmployeeDTO inputEmployee)
    {
        Employee_Entity employee = new Employee_Entity();

        employee.setName(inputEmployee.getName());
        employee.setEmail(inputEmployee.getEmail());
        employee.setAge(inputEmployee.getAge());

        Employee_Entity savedEmployee = employee_repository.save(employee);

        EmployeeDTO dto = new EmployeeDTO(savedEmployee.getName(),
                                          savedEmployee.getEmail(),
                                          savedEmployee.getAge()
                                  );

        return dto;
    }
}