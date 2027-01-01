package com.urgekol.code_module1_Introduction.Services;

import com.urgekol.code_module1_Introduction.DTO.EmployeeDTO;
import com.urgekol.code_module1_Introduction.Entities.Employee_Entity;
import com.urgekol.code_module1_Introduction.Global_Exception.EmployeeNotFoundException;
import com.urgekol.code_module1_Introduction.Repository.Employee_Repository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class Employee_Service
{
    private final Employee_Repository employee_repository;

    // Constructor Injection
    public Employee_Service(Employee_Repository employee_repository)
    {
        this.employee_repository = employee_repository;
    }

    // GET employee by ID
    public EmployeeDTO getEmployeeById(Integer id)
    {
        Employee_Entity employee = findEmployee(id);

        return convertToDTO(employee);
    }

    // GET All employees
    public List<EmployeeDTO> getEmployees()
    {
        List<Employee_Entity> employees = employee_repository.findAll();    // All rows from database

        List<EmployeeDTO> employeeDTOs = new ArrayList<>();                // Empty list

        for (Employee_Entity employee : employees)                         // One by one
        {
            EmployeeDTO employeeDTO = convertToDTO(employee);              // Entity → DTO

            employeeDTOs.add(employeeDTO);                                 // Add to the list
        }

        return employeeDTOs;
    }

    // POST Employee    -->     {Create Employee}
    public EmployeeDTO createEmployee(EmployeeDTO inputEmployee)
    {
        // Convert DTO → Entity
        Employee_Entity employee = convertToEntity(inputEmployee);

        Employee_Entity savedEmployee = employee_repository.save(employee);

        // Convert Entity → DTO
        return convertToDTO(savedEmployee);
    }

    // PUT employee with specific ID    -->     {Replace/Update Employee, IF not PRESENT then 404}
    public EmployeeDTO updateEmployeeId(Integer employeeId, EmployeeDTO employeeDTO)
    {
        Employee_Entity employee = findEmployee(employeeId);

        employee.setName(employeeDTO.getName());
        employee.setEmail(employeeDTO.getEmail());
        employee.setAge(employeeDTO.getAge());

        return convertToDTO(employee_repository.save(employee));
    }

    // PATCH employee with specific ID
    public EmployeeDTO patchEmployee(Integer employeeId, EmployeeDTO employeeDTO)
    {
        Employee_Entity employee = findEmployee(employeeId);

        if (employeeDTO.getName() != null)
        {
            employee.setName(employeeDTO.getName());
        }

        if (employeeDTO.getEmail() != null)
        {
            employee.setEmail(employeeDTO.getEmail());
        }

        if (employeeDTO.getAge() != null)
        {
            employee.setAge(employeeDTO.getAge());
        }

        Employee_Entity savedEmployee =
                employee_repository.save(employee);

        return convertToDTO(savedEmployee);
    }

    // DELETE employee with specific ID
    public void deleteEmployee(Integer employeeId)
    {
        Employee_Entity employee = findEmployee(employeeId);

        employee_repository.delete(employee);
    }

    // Helper Methods

    // Finds the employee, or throws the exception
    private Employee_Entity findEmployee(Integer id)
    {
        return employee_repository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(id));
    }

    // Converts Entity -> DTO
    private EmployeeDTO convertToDTO(Employee_Entity employee)
    {
        return new EmployeeDTO(
                employee.getId(),
                employee.getName(),
                employee.getEmail(),
                employee.getAge()
        );
    }

    // Converts DTO -> Entity
    private Employee_Entity convertToEntity(EmployeeDTO dto)
    {
        Employee_Entity employee = new Employee_Entity();

        employee.setName(dto.getName());
        employee.setAge(dto.getAge());
        employee.setEmail(dto.getEmail());

        employee.setDateOfJoining(LocalDate.now());
        employee.setIsActive(true);

        return employee;
    }
}