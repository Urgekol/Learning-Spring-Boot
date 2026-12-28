package com.urgekol.code_module1_Introduction.DTO;

import com.urgekol.code_module1_Introduction.Validation.ValidCustomerName;
import jakarta.validation.constraints.*;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDTO
{
    @ValidCustomerName
    private String name;

    @NotBlank(message = "Email cannot be blank")
    @Email(message = "Invalid email format")
    private String email;

    @NotNull(message = "Age is required")
    @Min(value = 18, message = "Employee must be at least 18 years old")
    @Max(value = 65, message = "Employee age cannot exceed 65")
    private Integer age;
}