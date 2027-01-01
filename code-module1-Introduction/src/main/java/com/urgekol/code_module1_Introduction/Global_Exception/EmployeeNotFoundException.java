package com.urgekol.code_module1_Introduction.Global_Exception;

public class EmployeeNotFoundException extends RuntimeException     // Our own exception
{
    public EmployeeNotFoundException(Integer employeeId)
    {
        super("Employee with ID " + employeeId + " not found");
    }
}