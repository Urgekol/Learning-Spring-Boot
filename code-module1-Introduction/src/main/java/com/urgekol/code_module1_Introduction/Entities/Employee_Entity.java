package com.urgekol.code_module1_Introduction.Entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@Table(name = "employees")
public class Employee_Entity
{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)     //.IDENTITY     or,     .SEQUENCE
    private int id;
    private String name;
    private String email;
    private int age;
    private LocalDate dateOfJoining;
    private Boolean isActive;
}
