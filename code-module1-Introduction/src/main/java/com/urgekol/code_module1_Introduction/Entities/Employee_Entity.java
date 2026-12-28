package com.urgekol.code_module1_Introduction.Entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Data                                                   // Generates Getters, Setters, toString(), equals(), and hashCode()
@NoArgsConstructor                                      // Generates a No-argument Constructor.
@AllArgsConstructor                                     // Generates a Constructor with all fields.
@Table(name = "employees")
public class Employee_Entity
{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)     // or GenerationType.IDENTITY / SEQUENCE
    private Integer id;                                 // Primary Key

    private String name;
    private String email;
    private Integer age;
    private LocalDate dateOfJoining;
    private Boolean isActive;
}