package com.urgekol.code_module1_Introduction.DTO;

import java.time.LocalDate;

public class EmployeeDTO
{
    private Integer id;
    private String name;
    private Double salary;
    private Integer age;
    private LocalDate dateOfJoining;
    private Boolean isWorking;
    public EmployeeDTO()
    {
        // default Constructor
    }
    public EmployeeDTO(Integer id, String name, Double salary,
                       Integer age, LocalDate dateOfJoining,
                       Boolean isWorking)
    {
        this.dateOfJoining = dateOfJoining;
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.age = age;
        this.isWorking = isWorking;
    }

    public Integer getId()
    {
        return id;
    }

    public String getName()
    {
        return name;
    }

    public Double getSalary()
    {
        return salary;
    }

    public Integer getAge()
    {
        return age;
    }

    public LocalDate getDateOfJoining()
    {
        return dateOfJoining;
    }

    public Boolean getIsWorking()
    {
        return isWorking;
    }
}